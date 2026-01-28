package com.example.repo;

import com.example.model.band;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface bandrepo extends JpaRepository<band, Long> {
}
