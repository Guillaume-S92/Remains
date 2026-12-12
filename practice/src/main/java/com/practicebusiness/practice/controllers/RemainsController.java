package com.practicebusiness.practice.controllers;


import com.practicebusiness.practice.dto.RemainsRequest;
import com.practicebusiness.practice.dto.RemainsResponse;
import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.service.RemainsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/remains")
public class RemainsController {

    private final RemainsService remainsService;

    public RemainsController( RemainsService remainsService){
        this.remainsService = remainsService;
    }

    @PostMapping
    public ResponseEntity<RemainsResponse> createRemains(@Valid @RequestBody RemainsRequest request){
        RemainsResponse response = remainsService.newRemains(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RemainsResponse> updatedRemains(@PathVariable Long id,@Valid @RequestBody RemainsRequest request){
        RemainsResponse response = remainsService.updatedRemains(id,request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRemains(@PathVariable Long id){
        remainsService.deleteRemains(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RemainsResponse>  findById(@PathVariable Long id){
        RemainsResponse response = remainsService.findById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<RemainsResponse>> getAllRemains(){
        List<RemainsResponse> response = remainsService.findAllRemains();
        return ResponseEntity.ok(response);
    }




}
