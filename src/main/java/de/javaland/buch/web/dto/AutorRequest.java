package de.javaland.buch.web.dto;

import jakarta.validation.constraints.NotBlank;

public record AutorRequest(
        @NotBlank(message = "Name darf nicht leer sein")
        String name,

        String email
) {
}
