package com.practicebusiness.practice.service;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.repository.RemainsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RemainsService {

    private final RemainsRepository remainsRepository;

    public RemainsService(RemainsRepository remainsRepository){
        this.remainsRepository = remainsRepository;
    }

    public Remains newRemains(Remains remains){
         Remains createRemains = new Remains();

         createRemains.setName(remains.getName());
         createRemains.setRemainsDate(LocalDateTime.now());

        return remainsRepository.save(createRemains);


    }

    public Remains updatedRemains(Long id, Remains updatedRemains){
        Remains remains = remainsRepository.findById(id).orElseThrow();

        remains.setName(updatedRemains.getName());

        return remainsRepository.save(remains);
    }

    public void deleteRemains(Long id){
        remainsRepository.deleteById(id);
    }

    public Remains findById(Long id){
       return remainsRepository.findById(id).orElseThrow();

    }

    public List<Remains>  findAllRemains(){
        return remainsRepository.findAll();
    }

}

