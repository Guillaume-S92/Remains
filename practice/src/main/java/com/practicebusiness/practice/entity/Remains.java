package com.practicebusiness.practice.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
public class Remains {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(min = 1, max = 100)
    private String name;

    @Column(nullable = false)
    private LocalDateTime remainsDate;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getRemainsDate() {
        return remainsDate;
    }

    public void setRemainsDate(LocalDateTime remainsDate) {
        this.remainsDate = remainsDate;
    }
}
