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


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id")
    private ArchaeologicalSite site;

    public ArchaeologicalSite getSite() {
        return site;
    }

    public void setSite(ArchaeologicalSite site) {
        this.site = site;
    }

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

    protected Remains(){
    }

    public Remains(String name) {
        this.name = name;
        this.remainsDate = LocalDateTime.now();
    }
}
