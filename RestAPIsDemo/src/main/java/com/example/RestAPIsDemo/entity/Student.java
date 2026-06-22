package com.example.RestAPIsDemo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data                  // Lombok: generates getters, setters, toString
@NoArgsConstructor     // Lombok: no-arg constructor
@AllArgsConstructor

//This class is one row in the student class
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name ;
    private String email;
    private String course;
}
