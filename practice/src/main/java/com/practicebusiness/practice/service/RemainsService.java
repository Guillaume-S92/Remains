package com.practicebusiness.practice.service;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.repository.RemainsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RemainsService {

    private final RemainsRepository remainsRepository;

    public RemainsService (RemainsRepository remainsRepository) {
        this.remainsRepository = remainsRepository;
    }

    public Remains newRemains(Remains remains){
        Remains newRemains = new Remains();

        newRemains.setName(remains.getName());
        newRemains.setRemainsDate(LocalDateTime.now());

        return remainsRepository.save(newRemains);
    }

    public Remains findRemainsById(Long id){
    return  remainsRepository.findById(id).orElseThrow();
    }

    public Remains updateRemains(Long id, Remains updateRemains){

        Remains remains = remainsRepository
                .findById(id)
                .orElseThrow();

        remains.setName(updateRemains.getName());

        return  remainsRepository.save(remains);

    }

}

