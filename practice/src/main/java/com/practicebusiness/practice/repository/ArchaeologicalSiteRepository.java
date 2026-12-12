package com.practicebusiness.practice.repository;

import com.practicebusiness.practice.entity.ArchaeologicalSite;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArchaeologicalSiteRepository extends JpaRepository<ArchaeologicalSite, Long> {
    ArchaeologicalSite removeArchaeologicalSitesById(Long id);
}
