package com.sgr.learn.Repositories;

import com.sgr.learn.Entity.Hospital;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HospitalRepository extends JpaRepository<Hospital,Long> {
    Optional<Hospital> findByEmail(@NotBlank(message = "Email is Required") String email);

    Optional<Hospital> findByPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber);
}

