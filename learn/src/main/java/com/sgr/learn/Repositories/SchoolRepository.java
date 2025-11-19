package com.sgr.learn.Repositories;

import com.sgr.learn.Entity.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School,Long> {
}
