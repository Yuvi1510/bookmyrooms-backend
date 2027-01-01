package com.bookmyrooms.main.controllers;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.dtos.response.UserResponseDto;
import com.bookmyrooms.main.entities.auth.CustomUserDetails;
import com.bookmyrooms.main.entities.auth.User;
import com.bookmyrooms.main.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/me")
    public ResponseEntity<?> getMe(){

        UserResponseDto dto = this.userService.getMe();

        return ResponseEntity.ok(dto);
    }

    @PostMapping("/{userId}/become-host")
    public ResponseEntity<?> becomeHost(@PathVariable Long userId){
        this.userService.becomeHost(userId);

        return ResponseEntity.ok("Please wait to be verified.");
    }
}
