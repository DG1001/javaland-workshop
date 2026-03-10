package de.javaland.buch.web.dto;

import de.javaland.buch.domain.Kategorie;

import java.time.LocalDateTime;

public record BuchResponse(
        Long id,
        String titel,
        String isbn,
        Integer erscheinungsjahr,
        Kategorie kategorie,
        Long autorId,
        String autorName,
        LocalDateTime erstelltAm,
        LocalDateTime aktualisiertAm
) {
}
