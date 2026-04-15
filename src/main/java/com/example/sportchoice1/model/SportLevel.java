package com.example.sportchoice1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class SportLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String level;

    @NotBlank(message= "This field is required. Please pick a sport")/*could be more than volleyball and dance since we can use
     1 to many relationship in tables for this database*/
    private String sport;

    @NotBlank(message="Sport Level is required. Please pick between Beginner, Intermediate and Advanced")
    private String sportLevel;

    //beginner, intermediate and advanced


}
