package com.bookmyrooms.main.entities.properties;

import com.bookmyrooms.main.entities.auth.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "host_table")
@Getter
@Setter
@NoArgsConstructor
public class HostProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hostProfileId;

    private boolean isVerified;

    private Date hostSince;

    @OneToMany(mappedBy = "hostProfile")
    private List<Property> listedProperties = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public void addProperty(Property property){
        this.listedProperties.add(property);
        property.setHostProfile(this);
    }

    public void removeProperty(Property property){
        this.listedProperties.remove(property);
        property.setHostProfile(null);
    }
}
