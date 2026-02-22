package com.example.petCareSystem.service;

import com.example.petCareSystem.dto.UserDto;

import java.util.Optional;

public interface UserService {

    UserDto registerUser(UserDto userDto, String password);

    Optional<UserDto> findByEmail(String email);

}
