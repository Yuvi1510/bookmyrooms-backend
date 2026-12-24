package com.bookmyrooms.main.repository;

import java.util.Optional;
import com.bookmyrooms.main.entities.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
