package com.bookmyrooms.main.services;

import com.bookmyrooms.main.dtos.request.UserRegistrationRequestDto;
import com.bookmyrooms.main.dtos.response.UserRegistrationResponseDto;
import com.bookmyrooms.main.entities.auth.Role;
import com.bookmyrooms.main.entities.auth.User;
import com.bookmyrooms.main.exceptions.DuplicateException;
import com.bookmyrooms.main.exceptions.ResourceNotFoundException;
import com.bookmyrooms.main.repository.RoleRepository;
import com.bookmyrooms.main.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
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
                "User Registered Seccessfully!"
        );

        return res;
    }

    @Override
    public void becomeHost(Long userId) {

    }
}
