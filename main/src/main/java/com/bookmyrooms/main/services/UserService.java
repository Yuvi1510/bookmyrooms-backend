package com.bookmyrooms.main.services;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.dtos.response.UserResponseDto;
import com.bookmyrooms.main.entities.auth.User;

public interface UserService {
    UserRegistrationResponseDto registerUser(UserRegistrationRequestDto registrationRequestDto);
    void becomeHost( );
    UserResponseDto getMe();
    User getAuthenticatedUser();
}
