package com.bookmyrooms.main.dtos;

import com.bookmyrooms.main.dtos.response.HostProfileDto;
import com.bookmyrooms.main.entities.properties.PropertyAddress;
import com.bookmyrooms.main.entities.properties.PrivacyOption;
import com.bookmyrooms.main.entities.properties.Location;
import com.bookmyrooms.main.enums.PropertyType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PropertyDto {
    private Long propertyId;
    private String title;
    private String description;
    private PropertyAddress address;
    private PropertyType propertyType;
    private PrivacyOption privacyOption;
    private String imageName;
    private double latitude;
    private double longitude;
    private boolean isVerified;
    private HostProfileDto hostProfileDto = new HostProfileDto();


    public PropertyDto(Long propertyId, String title, String description, PropertyAddress address, PrivacyOption privacyOption, boolean isVerified){
        this.propertyId = propertyId;
        this.title = title;
        this.description = description;
        this.address = address;
        this.privacyOption = privacyOption;
        this.isVerified = isVerified;
    }
}
