package com.springboot.HospitalManagementSystem.Service;

import com.springboot.HospitalManagementSystem.Dto.DoctorResponseDto;
import com.springboot.HospitalManagementSystem.Dto.OnBoardDoctorRequestDto;
import com.springboot.HospitalManagementSystem.Entity.Doctor;
import com.springboot.HospitalManagementSystem.Entity.User;
import com.springboot.HospitalManagementSystem.Entity.type.RoleType;
import com.springboot.HospitalManagementSystem.Repository.DoctorRepository;
import com.springboot.HospitalManagementSystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctor->modelMapper.map(doctor,DoctorResponseDto.class))
                .collect(Collectors.toList());

    }

    @Transactional
    public DoctorResponseDto onBoardNewDoctor(OnBoardDoctorRequestDto onBoardDoctorRequestDto) {
        User user=userRepository.findById(onBoardDoctorRequestDto.getUserId()).orElse(null);
        if(doctorRepository.existsById(onBoardDoctorRequestDto.getUserId()))
            throw new IllegalArgumentException("The user is already a doctor");

        Doctor doctor=Doctor.builder()
                .name(onBoardDoctorRequestDto.getName())
                .specialization(onBoardDoctorRequestDto.getSpecialization())
                .user(user)
                .build();

        user.getRoles().add(RoleType.DOCTOR);
        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);

    }
}
