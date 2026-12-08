package com.practicebusiness.practice.service;

import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.repository.RemainsRepository;
import org.springframework.stereotype.Service;

@Service
public class RemainsService {

    private final RemainsRepository remainsRepository;


    public RemainsService( RemainsRepository remainsRepository){
        this.remainsRepository = remainsRepository;
    }

    public Remains createRemains(Remains remains){
        Remains newRemains = new Remains();

        newRemains.setName(remains.getName());
        newRemains.setRemainDate(remains.getRemainDate());

        return remainsRepository.save(newRemains);

    }


}

