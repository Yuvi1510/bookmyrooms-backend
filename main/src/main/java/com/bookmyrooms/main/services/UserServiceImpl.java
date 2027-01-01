package com.bookmyrooms.main.services;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.dtos.response.UserResponseDto;
import com.bookmyrooms.main.entities.auth.CustomUserDetails;
import com.bookmyrooms.main.entities.auth.Role;
import com.bookmyrooms.main.entities.auth.User;
import com.bookmyrooms.main.entities.properties.HostProfile;
import com.bookmyrooms.main.exceptions.DuplicateException;
import com.bookmyrooms.main.exceptions.ResourceNotFoundException;
import com.bookmyrooms.main.exceptions.UnauthorizedException;
import com.bookmyrooms.main.repository.RoleRepository;
import com.bookmyrooms.main.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserRegistrationResponseDto registerUser(UserRegistrationRequestDto registrationRequestDto) {
        Optional<User> existingUser = userRepository.findByEmail(registrationRequestDto.getEmail());

        if(existingUser.isPresent()){
            throw new DuplicateException("User","email",registrationRequestDto.getEmail());
        }

        User user = new User(
                registrationRequestDto.getFullName(),
                registrationRequestDto.getDob(),
                registrationRequestDto.getEmail(),
                registrationRequestDto.getPhone()
        );

        // set the hashed pw
        user.setPassword(passwordEncoder.encode(
                registrationRequestDto.getPassword()
        ));

        // set enables true
        user.setEnabled(true);

        // set role for user
        Optional<Role> optional = roleRepository.findByName("ROLE_USER");
        Role role = optional.orElseThrow(() -> new ResourceNotFoundException("Role", "name","ROLE_USER"));
        user.getRoles().add(role);

        // save user
        User savedUser = userRepository.save(user);

        UserRegistrationResponseDto res = new UserRegistrationResponseDto(
                "User Registered Successfully!"
        );

        return res;
    }

    @Override
    @Transactional
    public void becomeHost() {
        User user = this.getAuthenticatedUser();
        // fetch role
        Optional<Role> roleOptional = this.roleRepository.findByName("ROLE_HOST");
        Role role = roleOptional.orElseThrow(() -> new ResourceNotFoundException("Role", "name","ROLE_Host"));
        // add role
        user.getRoles().add(role);

        HostProfile hostProfile = new HostProfile();
        hostProfile.setVerified(false);

        user.setProfile(hostProfile);
    }

    @Override
    public UserResponseDto getMe() {
       User user = this.getAuthenticatedUser();
        UserResponseDto userResponseDto = this.modelMapper.map(user, UserResponseDto.class);
        userResponseDto.getHostProfile().setHostName(user.getHostProfile().getUser().getFullName());

        return  userResponseDto;
    }

    @Override
    public User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        JwtAuthenticationToken jwtAuthentication = (JwtAuthenticationToken) authentication;
        String email = jwtAuthentication.getToken().getSubject();

        Optional<User> optional = this.userRepository.findByEmail(email);
        User user = optional.orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        return user;
    }


}
