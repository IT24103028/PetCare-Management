package com.example.petCareSystem.mapper;

import com.example.petCareSystem.dto.UserDto;
import com.example.petCareSystem.model.User;

public class UserMapper {

    public static UserDto toDTO(User user){
        if(user == null){
            return null;
        }
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());
        return dto;
    }

    public static User toEntity(UserDto userDto){
        if(userDto == null){
            return null;
        }
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setRole(userDto.getRole());
        return user;
    }

}
