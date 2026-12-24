package com.bookmyrooms.main.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegistrationRequestDto {
    private String fullName;
    private int age;
    private String email;
    private String phone;
    private String password;
}
