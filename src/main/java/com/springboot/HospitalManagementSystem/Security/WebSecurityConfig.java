package com.springboot.HospitalManagementSystem.Security;


import com.springboot.HospitalManagementSystem.Entity.type.PermissionType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import static com.springboot.HospitalManagementSystem.Entity.type.PermissionType.*;
import static com.springboot.HospitalManagementSystem.Entity.type.RoleType.ADMIN;
import static com.springboot.HospitalManagementSystem.Entity.type.RoleType.DOCTOR;

@Configuration
@RequiredArgsConstructor
@Slf4j
@EnableMethodSecurity//method level authority managing annotation.
public class WebSecurityConfig {

    private final JWTAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2Successhandler;
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Bean
    public SecurityFilterChain configure(HttpSecurity http)
            throws Exception {

                http
                    .csrf(csrfConfig -> csrfConfig.disable())
                    .sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**","/auth/**").permitAll()
                       /* .requestMatchers(HttpMethod.DELETE,"/admin/**")
                        .hasAnyRole(APPOINTMENTT_DELETE.name(),USER_MANAGE.name())*/
                        .requestMatchers(HttpMethod.DELETE, "/admin/**").hasAnyAuthority(APPOINTMENT_DELETE.name(),USER_MANAGE.name())
                        .requestMatchers("/doctors/**").hasAnyRole(DOCTOR.name(),ADMIN.name())
                        .anyRequest().authenticated()
                )
                        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                        .oauth2Login(oAuth2 ->oAuth2
                                .failureHandler((request, response, exception) -> {
                                    log.error("OAuth2 error :{}",exception.getMessage());
                                    handlerExceptionResolver.resolveException(request,response,null,exception);
                                })
                                        .successHandler(oAuth2Successhandler)
                                )
                        .exceptionHandling(exceptionHandlingConfigurer ->
                                exceptionHandlingConfigurer.accessDeniedHandler((request,response,accessDeniedException)->{
                                    handlerExceptionResolver.resolveException(request,response,null,accessDeniedException);
                                }));

      //          .formLogin(Customizer.withDefaults());

        return http.build();
    }





}