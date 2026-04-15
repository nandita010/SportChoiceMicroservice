package com.example.sportchoice1.repository;

import com.example.sportchoice1.model.SportLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SportRepo extends JpaRepository<SportLevel, String> {
    List<SportLevel> findBySportLevelMethod(String sportLevelMethod);

}

