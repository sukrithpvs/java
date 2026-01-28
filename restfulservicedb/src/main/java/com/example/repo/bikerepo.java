package com.example.repo;

import com.example.model.bike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface bikerepo extends JpaRepository< bike,Integer> {

}
