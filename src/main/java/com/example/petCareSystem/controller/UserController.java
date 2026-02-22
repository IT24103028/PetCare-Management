package com.example.petCareSystem.controller;


import com.example.petCareSystem.dto.UserDto;
import com.example.petCareSystem.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@AllArgsConstructor


public class UserController {
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto){
        UserDto savedUser = userService.registerUser(userDto,userDto.getPassword());
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
}
