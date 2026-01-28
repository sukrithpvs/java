package com.example.repo;

import com.example.model.book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface bookrepo extends JpaRepository< book,Integer> {

}
