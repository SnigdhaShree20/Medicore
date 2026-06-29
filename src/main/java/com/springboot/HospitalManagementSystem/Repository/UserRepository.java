package com.springboot.HospitalManagementSystem.Repository;

import com.springboot.HospitalManagementSystem.Entity.User;
import com.springboot.HospitalManagementSystem.Entity.type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByProviderIdAndProviderType(String providerId, AuthProviderType providertype);
}