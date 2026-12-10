package com.practicebusiness.practice.controllers;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.service.RemainsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/remains")
public class RemainsController {

    private RemainsService remainsService;

    public RemainsController(RemainsService remainsService){
        this.remainsService = remainsService;
    }

    @PostMapping
    public ResponseEntity<Remains> createRemains(@RequestBody Remains remains){
        Remains response = remainsService.newRemains(remains);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Remains> getRemainsById(@PathVariable Long id){
        Remains response = remainsService.findRemainsById(id);

        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Remains> updateRemains(@PathVariable Long id, @RequestBody Remains updateRemains){
        Remains reponse = remainsService.updateRemains(id, updateRemains);

        return ResponseEntity.ok(reponse);
    }



}
