package com.bookmyrooms.main.entities.properties;

import com.bookmyrooms.main.entities.rooms.Room;
import com.bookmyrooms.main.enums.PropertyType;
import com.bookmyrooms.main.utilities.BooleanToStringConverter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.locationtech.jts.geom.Point;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "properties")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long propertyId;

    @Column(unique = true, nullable = false, length = 50)
    private String title;

    @Column(nullable = false, length = 200)
    private String description;

    @Enumerated(EnumType.STRING)
    private PropertyType propertyType;

    @Column(columnDefinition = "geography(Point, 4326)")
    private Point location;

    @OneToOne(mappedBy = "property", cascade = CascadeType.ALL)
    @JsonIgnore
    private PropertyAddress propertyAddress;

    @Convert(converter = BooleanToStringConverter.class) // converts true/false to yes/no in db table
    private boolean isVerified = false;

    @OneToMany(mappedBy = "property",
        cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Room> rooms = new ArrayList<>();

    @ManyToOne
    private PrivacyOption privacyOption;

    @OneToOne(mappedBy = "property", cascade = CascadeType.ALL)
    @JsonIgnore
    private PropertyImage propertyImage;

    // helper class to add and remove rooms
    public void addRoom(Room room){
        rooms.add(room);
        room.setProperty(this);
    }

    public void removeRoom(Room room){
        rooms.remove(room);
        room.setProperty(null);
    }

    public void setPropertyImage(PropertyImage propertyImage){
        this.propertyImage = propertyImage;
        propertyImage.setProperty(this);
    }

    public void setPropertyAddress(PropertyAddress propertyAddress){
        this.propertyAddress = propertyAddress;
        propertyAddress.setProperty(this);
    }

    public void setPrivacyOption(PrivacyOption privacyOption){
        this.privacyOption = privacyOption;
        privacyOption.getProperty().add(this);
    }
}
