package com.bookmyrooms.main.services;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;

public interface UserService {
    UserRegistrationResponseDto registerUser(UserRegistrationRequestDto registrationRequestDto);
    void becomeHost(Long userId);
}
