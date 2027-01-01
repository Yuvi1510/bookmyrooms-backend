package com.bookmyrooms.main.services;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.dtos.response.UserResponseDto;

public interface UserService {
    UserRegistrationResponseDto registerUser(UserRegistrationRequestDto registrationRequestDto);
    void becomeHost(Long userId);
    UserResponseDto getMe();
}
