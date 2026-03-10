package de.javaland.buch.web.dto;

import de.javaland.buch.domain.Kategorie;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Bug 2: Validation-Annotations sind vorhanden, aber @Valid fehlt im Controller
public record BuchRequest(
        @NotBlank(message = "Titel darf nicht leer sein")
        String titel,

        @NotBlank(message = "ISBN darf nicht leer sein")
        String isbn,

        @NotNull(message = "Erscheinungsjahr ist pflicht")
        Integer erscheinungsjahr,

        @NotNull(message = "Kategorie ist pflicht")
        Kategorie kategorie,

        @NotNull(message = "AutorId ist pflicht")
        Long autorId
) {
}
