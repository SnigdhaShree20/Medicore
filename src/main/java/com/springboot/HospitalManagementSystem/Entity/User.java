package com.springboot.HospitalManagementSystem.Entity;

import com.springboot.HospitalManagementSystem.Entity.type.AuthProviderType;
import com.springboot.HospitalManagementSystem.Entity.type.RoleType;
import com.springboot.HospitalManagementSystem.Security.RolePermissionMapping;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private String username;
    private String password;

    private String providerId;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<RoleType> roles= new HashSet<>();

    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;





    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       /* return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_"+role.name()))
                .collect(Collectors.toSet());*/
        Set<SimpleGrantedAuthority> authorities= new HashSet<>();
        roles.forEach(
                role->{
                    Set<SimpleGrantedAuthority> permissions= RolePermissionMapping.getAuthoritiesForRole(role);
                    authorities.addAll(permissions);
                    authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
                }
        );
        return authorities;
    }
}
