package com.bookmyrooms.main.dtos.request;

import com.bookmyrooms.main.entities.properties.PropertyAddress;
import com.bookmyrooms.main.entities.properties.Location;
import com.bookmyrooms.main.enums.PropertyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.aspectj.bridge.Message;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PropertyListingRequest {
    @NotNull(message = "Address can not be null!")
    private PropertyAddress propertyAddress;

    @NotNull(message = "Property structure can not be null")
    private PropertyType propertyStructure;

    @NotBlank(message = "Privacy type can not be empty, null or blank")
    private String privacyType;

    @NotNull(message = "Location can not be null")
    private Location location;

    @NotBlank(message = "Title can not be empty, null or blank")
    private String title;

    @NotBlank(message = "Description can not be empty, null or blank")
    private String description;

    // capacity(floor plan), amenities and pricing will be included in the add rooms feature
    // only one image for property
    // multiple images for room

}
