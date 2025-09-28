package com.kalakriti.userservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.sharedlibrary.dto.UserDto;
import com.kalakriti.sharedlibrary.enums.UserType;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;
import com.kalakriti.userservice.entity.User;
import com.kalakriti.userservice.mapper.UserMapper;
import com.kalakriti.userservice.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public UserDto getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(UserMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
    }

    public List<UserDto> getUsersByType(UserType type) {
        return userRepository.findAll()
                .stream()
                .filter(user -> user.getUserType() == type)
                .map(UserMapper::toDto)
                .toList();
    }

    @Transactional
    public User save(User user) {
        return userRepository.save(user);
    }
}
