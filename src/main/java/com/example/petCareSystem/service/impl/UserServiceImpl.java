package com.example.petCareSystem.service.impl;

import com.example.petCareSystem.dto.UserDto;
import com.example.petCareSystem.mapper.UserMapper;
import com.example.petCareSystem.model.User;
import com.example.petCareSystem.repository.UserRepository;
import com.example.petCareSystem.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor

public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Override
    public UserDto registerUser(UserDto userDto, String password) {
        if(userRepository.findByEmail(userDto.getEmail()).isPresent()){
            throw new RuntimeException("User already exists with email: "+ userDto.getEmail());
        }
        User user = UserMapper.toEntity(userDto);
        user.setPassword(password);

        User savedUser = userRepository.save(user);
        return UserMapper.toDTO(savedUser);
    }

    @Override
    public Optional<UserDto> findByEmail(String email) {
        return userRepository.findByEmail(email)
        .map(UserMapper::toDTO);
    }
}
