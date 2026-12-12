package com.practicebusiness.practice.exception;

public class RemainsNotFoundException extends RuntimeException {
    public RemainsNotFoundException(Long id) {
        super("Remains not found with id " + id);
    }
}
