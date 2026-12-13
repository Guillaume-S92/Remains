package com.practicebusiness.practice.service;


import com.practicebusiness.practice.dto.RemainsRequest;
import com.practicebusiness.practice.dto.RemainsResponse;
import com.practicebusiness.practice.entity.ArchaeologicalSite;
import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.exception.ArchaeologicalSiteNotFoundException;
import com.practicebusiness.practice.exception.RemainsNotFoundException;
import com.practicebusiness.practice.repository.ArchaeologicalSiteRepository;
import com.practicebusiness.practice.repository.RemainsRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RemainsService {

    private final RemainsRepository remainsRepository;
    private final ArchaeologicalSiteRepository archaeologicalSiteRepository;

    public RemainsService(RemainsRepository remainsRepository, ArchaeologicalSiteRepository archaeologicalSiteRepository ) {
        this.remainsRepository = remainsRepository;
        this.archaeologicalSiteRepository = archaeologicalSiteRepository;
    }


    private RemainsResponse toResponse(Remains remains){
        return new RemainsResponse(
                remains.getId(),
                remains.getName(),
                remains.getRemainsDate(),
                remains.getSite() !=null ? remains.getSite().getId() : null,
                remains.getSite() !=null ? remains.getSite().getName() : null

        );

    }

    private Remains findRemainsOrThrow(Long id){
        Remains remains = remainsRepository.findById(id).orElseThrow(() -> new RemainsNotFoundException(id));

        return remains;
    }

    public RemainsResponse findById(Long id) {
        Remains remains = findRemainsOrThrow(id);

        return toResponse(remains);
    }

    public List<RemainsResponse> findAllRemains() {

        List<RemainsResponse> responses = remainsRepository.findAllWithSite().stream()
                .map( r  -> toResponse(r))
                .toList();

        return responses;


    }

    public RemainsResponse newRemains(RemainsRequest request) {
        Remains remains = new Remains(
                request.name()
        );

        if (request.siteId() != null) {
            extracted(request, remains);
        }

        Remains savedRemains = remainsRepository.save(remains);

        return toResponse(savedRemains);

    }

    @Transactional
    public RemainsResponse updatedRemains(Long id, RemainsRequest request){

        Remains remains = findRemainsOrThrow(id);

        remains.setName(request.name());

        if (request.siteId() != null) {
            extracted(request, remains);
        } else {
            remains.setSite(null);
        }


            return toResponse(remains);

    }

    private void extracted(RemainsRequest request, Remains remains) {
        remains.setSite(archaeologicalSiteRepository.findById(request.siteId()).orElseThrow(() -> new ArchaeologicalSiteNotFoundException(request.siteId())));
    }

    public void deleteRemains(Long id){
        if (!remainsRepository.existsById(id)) {
            throw new RemainsNotFoundException(id);
        }
        remainsRepository.deleteById(id);
    }

}

