package com.kalakriti.userservice.service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.sharedlibrary.dto.JwtResponse;
import com.kalakriti.sharedlibrary.dto.LoginRequest;
import com.kalakriti.sharedlibrary.dto.LoginResponse;
import com.kalakriti.sharedlibrary.dto.UserDto;
import com.kalakriti.sharedlibrary.dto.UserRegistrationRequest;
import com.kalakriti.sharedlibrary.exception.BadRequestException;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;
import com.kalakriti.userservice.entity.User;
import com.kalakriti.userservice.mapper.UserMapper;
import com.kalakriti.userservice.repository.UserRepository;
import com.kalakriti.userservice.security.JwtTokenService;

@Service
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenService jwtTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    public UserDto register(UserRegistrationRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setUserType(request.userType());

        User saved = userRepository.save(user);
        return UserMapper.toDto(saved);
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsernameOrEmail(request.usernameOrEmail(), request.usernameOrEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found for credentials provided"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }

    List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + user.getUserType().name()));

    String token = jwtTokenService.generateToken(
        new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPassword(),
            authorities
        ),
        Map.of(
            "userId", user.getId(),
            "email", user.getEmail(),
            "userType", user.getUserType().name()
        )
    );
        Instant expiresAt = jwtTokenService.getExpirationInstant(token);
        return new LoginResponse(
                UserMapper.toDto(user),
                JwtResponse.ofBearer(token, expiresAt)
        );
    }
}
