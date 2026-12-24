package com.bookmyrooms.main.controllers;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationRequestDto registrationRequestDto){
        UserRegistrationResponseDto res =  this.userService.registerUser(registrationRequestDto);

        return ResponseEntity.ok(res);
    }
}
