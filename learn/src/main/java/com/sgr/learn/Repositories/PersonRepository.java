package com.sgr.learn.Repositories;

import com.sgr.learn.Entity.Person;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person,Long> {
    Optional<Person> findByEmail(@NotBlank(message = "Email is Required") String email);

    Optional<Person> findByPhoneNumber(@NotBlank(message = "PhoneNumber is Required") String phoneNumber);
}


