package com.bookmyrooms.main.entities.auth;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class UserAddress {
    private String city;
    private String province;
    private String country;
    private String street;
    private String postal_code;
}
