package com.springboot.HospitalManagementSystem.Security;

import com.springboot.HospitalManagementSystem.Dto.LoginRequestDto;
import com.springboot.HospitalManagementSystem.Dto.LoginResponseDto;
import com.springboot.HospitalManagementSystem.Dto.SignupRequestDto;
import com.springboot.HospitalManagementSystem.Dto.SignupResponseDto;
import com.springboot.HospitalManagementSystem.Entity.Patient;
import com.springboot.HospitalManagementSystem.Entity.User;
import com.springboot.HospitalManagementSystem.Entity.type.AuthProviderType;
import com.springboot.HospitalManagementSystem.Entity.type.RoleType;
import com.springboot.HospitalManagementSystem.Repository.PatientRepository;
import com.springboot.HospitalManagementSystem.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequestDto.getUsername(),
                                loginRequestDto.getPassword()
                        )
                );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(
                token,
                user.getId()
        );
    }
    public User signUpInternal(SignupRequestDto signupRequestDto,String providerId,AuthProviderType authProviderType) {
        User user=userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        if(user != null){
            throw new IllegalArgumentException("Username is already taken");
        }
        user=User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(signupRequestDto.getRoles())
                .build();
        if(authProviderType == AuthProviderType.EMAIL){
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }
        userRepository.save(user);

        Patient patient= Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getUsername())
                .user(user)
                .build();
        patientRepository.save(patient);

        return user;
    }
    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
        User user=signUpInternal(signupRequestDto,null,AuthProviderType.EMAIL);
        return new SignupResponseDto(
                user.getId(),
                user.getUsername()
        );
    }

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId)
    {
        AuthProviderType providertype=authUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId=authUtil.determineProviderIdFromOAuth2User(oAuth2User,registrationId);

        User user=userRepository.findByProviderIdAndProviderType(providerId,providertype).orElse(null);
        String email=oAuth2User.getAttribute("email");
        String name=oAuth2User.getAttribute("name");

        User emailUser=userRepository.findByUsername(email).orElse(null);

        if(user== null && emailUser==null){
            //signup flow
            String username=authUtil.determineUsernameFromOAuth2User(oAuth2User,registrationId,providerId);
            user=signUpInternal(new SignupRequestDto(username,null,name,Set.of(RoleType.PATIENT)),providerId,providertype);

        }
        else if(user!=null)
        {
            if(email !=null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }
        else {
            throw new BadCredentialsException("the email is already registered with the provider"+emailUser.getProviderType());
        }
        LoginResponseDto loginResponseDto=new LoginResponseDto(authUtil.generateAccessToken(user),user.getId());
        return ResponseEntity.ok(loginResponseDto);
    }


}