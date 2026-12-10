package com.practicebusiness.practice.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Remains {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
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
