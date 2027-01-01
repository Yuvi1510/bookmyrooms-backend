package com.bookmyrooms.main.dtos.response;

import com.bookmyrooms.main.entities.auth.Role;
import com.bookmyrooms.main.entities.auth.UserAddress;
import com.bookmyrooms.main.entities.properties.HostProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private Long id;
    private String fullName;
    private Date dob;
    private String email;
    private String phone;
    private boolean isEnabled;
    private UserAddress userAddress;
    private HostProfileDto hostProfile;
    private List<Role> roles;
}
