package com.bookmyrooms.main.controllers;

import com.bookmyrooms.main.dtos.request.LoginRequestDto;
import com.bookmyrooms.main.dtos.response.LoginResponseDto;
import com.bookmyrooms.main.dtos.response.UserResponseDto;
import com.bookmyrooms.main.entities.auth.User;
import com.bookmyrooms.main.exceptions.ResourceNotFoundException;
import com.bookmyrooms.main.services.JwtService;
import com.bookmyrooms.main.services.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    public AuthController(JwtService jwtService, AuthenticationManager authenticationManager, UserService userService) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequestDto loginRequestDto,
            HttpServletResponse response){
        Authentication authenticationRequest =
                UsernamePasswordAuthenticationToken.unauthenticated(
                        loginRequestDto.getEmail(),
                        loginRequestDto.getPassword()
                );

        Authentication authentication = authenticationManager.authenticate(authenticationRequest);

        String jwtToken = jwtService.generateJwtToken(authentication);

        // Create secure cookie
        ResponseCookie cookie = ResponseCookie
                .from("access_token", jwtToken)
                .httpOnly(true)
                .secure(false) // Development only: localhost HTTP
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMinutes(15))
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
        );

      UserResponseDto dto = this.userService.getMe();

      return ResponseEntity.ok(dto);

    }

}
