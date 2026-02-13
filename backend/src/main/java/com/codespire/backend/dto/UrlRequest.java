package com.codespire.backend.dto;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class UrlRequest {

    @NotBlank(message = "url must not empty")
    @URL(message = "Invalid url Format")
    private String originalUrl;

}
