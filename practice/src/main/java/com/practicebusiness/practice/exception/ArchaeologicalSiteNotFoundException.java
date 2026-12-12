package com.practicebusiness.practice.exception;

public class ArchaeologicalSiteNotFoundException extends RuntimeException {
    public ArchaeologicalSiteNotFoundException(Long id) {
        super("Archaeological site with id " + id + " not found");
    }
}
