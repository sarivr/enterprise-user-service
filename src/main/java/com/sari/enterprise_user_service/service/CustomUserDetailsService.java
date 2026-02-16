package com.sari.enterprise_user_service.service;

import com.sari.enterprise_user_service.dto.CreateUserRequest;
import com.sari.enterprise_user_service.dto.LoginRequest;
import com.sari.enterprise_user_service.dto.LoginResponse;
import com.sari.enterprise_user_service.dto.UserResponse;
import com.sari.enterprise_user_service.entity.Role;
import com.sari.enterprise_user_service.entity.User;
import com.sari.enterprise_user_service.repository.RoleRepository;
import com.sari.enterprise_user_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public UserResponse createUser(CreateUserRequest createUserRequest)
    {
        if(userRepository.existsByEmail(createUserRequest.email()))
        {
            throw new RuntimeException("Email Already exists");
        }
        Role role = roleRepository.findByName("ROLE_USER").orElseThrow(()->
                new RuntimeException("Role not found"));
        User user =new User();
        user.setEmail(createUserRequest.email());
        user.setPassword(passwordEncoder.encode(createUserRequest.password()));
        user.setUsername(createUserRequest.username());

        userRepository.save(user);

        UserResponse userResponse = new UserResponse(
                user.getId(), user.getUsername(), user.getEmail());

        return userResponse;

    }

    public LoginResponse login(LoginRequest request)
    {
        User user = userRepository.findByUsername(request.username()).orElseThrow(
                ()-> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(request.password(), user.getPassword()))
        {
            throw new RuntimeException("Invalid password");
        }
        String token = jwtService.generateToken(user.getUsername());

        return new LoginResponse(token);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).
                orElseThrow(()-> new RuntimeException("User not found"));
        return org.springframework.security.core.userdetails.User
                .builder().
                username(user.getUsername()).
                password(user.getPassword()).
                authorities(user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getName())).toList()).
                build();
    }
}
