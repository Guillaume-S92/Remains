package com.practicebusiness.practice.repository;


import com.practicebusiness.practice.entity.Remains;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RemainsRepository extends JpaRepository <Remains, Long> {

   /* @Override
    @EntityGraph(attributePaths = {"site"} )
    List<Remains>  findAll(); */



    @Query("SELECT r FROM Remains r LEFT JOIN FETCH r.site")
    List<Remains> findAllWithSite();

}
