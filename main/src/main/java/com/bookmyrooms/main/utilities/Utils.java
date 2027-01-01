package com.bookmyrooms.main.utilities;

import com.bookmyrooms.main.dtos.PropertyDto;
import com.bookmyrooms.main.entities.properties.Location;
import com.bookmyrooms.main.entities.properties.Property;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Utils {

    @Bean
    public ModelMapper modelMapper(){

        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(Property.class, PropertyDto.class)
                .addMapping(
                        s-> s.getLocation().getX(), PropertyDto::setLatitude
                )
                .addMapping(
                        s -> s.getLocation().getY(), PropertyDto::setLongitude
                );

//        modelMapper.typeMap(Room.class, RoomDto.class)
//                .addMapping(
//                        // causes n+1 query problem better to use join fetch
//                        r -> r.getProperty().getPropertyName() , RoomDto::setPropertyName
//                );

        return modelMapper;
    }


}
