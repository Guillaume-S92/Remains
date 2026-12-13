package com.practicebusiness.practice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RemainsResponse(
        Long id,
        String name,
        LocalDateTime dateRemains,
        Long siteId,
        String siteName

){
}
