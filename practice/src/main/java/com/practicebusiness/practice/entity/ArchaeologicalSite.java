package com.practicebusiness.practice.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ArchaeologicalSite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String name;

    @Column(nullable = false,length = 100)
    private String location;

    @OneToMany(mappedBy = "site")
    private List<Remains> remains = new ArrayList<>();


    public ArchaeologicalSite(String name, String location) {
        this.name = name;
        this.location = location;
    }
    protected ArchaeologicalSite() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
