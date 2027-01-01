package com.bookmyrooms.main.entities.auth;

import com.bookmyrooms.main.entities.properties.HostProfile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private Date dob;
    private String email;
    private String phone;
    private String password;
    private boolean isEnabled;

    @Embedded
    private UserAddress userAddress;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    private HostProfile hostProfile;

    @ManyToMany
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles = new ArrayList<>();

    public User(String fullName,Date dob, String email, String phone) {
        this.fullName = fullName;
        this.dob = dob;
        this.email = email;
        this.phone = phone;
    }

    public void setProfile(HostProfile profile){
        this.hostProfile = profile;
        profile.setUser(this);
    }
    public void removeProfile(){
        this.hostProfile.setUser(null);
        this.hostProfile = null;
    }

}
