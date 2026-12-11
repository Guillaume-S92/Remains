package com.practicebusiness.practice.service;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.repository.RemainsRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RemainsService {

    private final RemainsRepository remainsRepository;

    public RemainsService(RemainsRepository remainsRepository){
        this.remainsRepository = remainsRepository;
    }

    public Remains findById(Long id) {
        return remainsRepository.findById(id).orElseThrow();
    }

   public List<Remains> finallRemains(){
        return remainsRepository.findAll();

   }

    public Remains NewRemains(Remains remains){
        Remains newRemains = new Remains();

        newRemains.setName(remains.getName());
        newRemains.setRemainsDate(LocalDateTime.now());

        return remainsRepository.save(newRemains);
    }

    public Remains updateRemains(Long id,Remains updatedRemains){
        Remains updated = findById(id);
        updated.setName(updatedRemains.getName());

        return remainsRepository.save(updated);
    }

    public void deleteRemains(Long id){
        if (!remainsRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        remainsRepository.deleteById(id);
    }

}

