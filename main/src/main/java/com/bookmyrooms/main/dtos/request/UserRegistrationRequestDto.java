package com.bookmyrooms.main.dtos.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class UserRegistrationRequestDto {
    private String fullName;
    private Date dob;
    private String email;
    private String phone;
    private String password;
}
