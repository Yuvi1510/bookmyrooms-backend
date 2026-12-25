package com.bookmyrooms.main.repository;

import com.bookmyrooms.main.entities.properties.HostProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostProfileRepository extends JpaRepository<HostProfile, Long> {
}
