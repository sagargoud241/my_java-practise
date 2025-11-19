package com.sgr.learn.Repositories;
import com.sgr.learn.Entity.House;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HouseRepository extends JpaRepository<House,Long> {
    //Optional<House> findByEmail(@NotBlank(message = "Email is Requires") String email);
    Optional<House> findByEmail(String email);

    Optional<House> findByPhoneNumber(@NotBlank(message = "PhoneNumber is Requires") Integer phoneNumber);
}
