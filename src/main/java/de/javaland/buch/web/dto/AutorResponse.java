package de.javaland.buch.web.dto;

public record AutorResponse(
        Long id,
        String name,
        String email,
        int anzahlBuecher
) {
}
