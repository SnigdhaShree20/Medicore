package com.springboot.HospitalManagementSystem.Dto;

import com.springboot.HospitalManagementSystem.Entity.type.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class SignupRequestDto {
    private String name;
    private String username;
    private String password;

    private Set<RoleType> roles= new HashSet<>();
}
