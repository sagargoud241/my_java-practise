package com.sgr.learn.Repositories;

import com.sgr.learn.Entity.Business;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessRepository extends JpaRepository<Business,Long> {


    Optional<Business> findByEmail(@NotBlank(message = "Email is Required") String email);

    Optional<Business> findByPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber);
}
