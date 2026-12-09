package com.practicebusiness.practice.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Remains {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private LocalDateTime remainDate;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getRemainDate() {
        return remainDate;
    }

    public void setRemainDate(LocalDateTime remainDate) {
        this.remainDate = remainDate;
    }
}
