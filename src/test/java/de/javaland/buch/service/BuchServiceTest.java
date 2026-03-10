package de.javaland.buch.service;

import de.javaland.buch.domain.Autor;
import de.javaland.buch.domain.Buch;
import de.javaland.buch.domain.Kategorie;
import de.javaland.buch.repository.AutorRepository;
import de.javaland.buch.repository.BuchRepository;
import de.javaland.buch.web.dto.BuchRequest;
import de.javaland.buch.web.dto.BuchResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuchServiceTest {

    @Mock
    private BuchRepository buchRepository;

    @Mock
    private AutorRepository autorRepository;

    @InjectMocks
    private BuchService buchService;

    @Test
    void shouldCreateBuch() {
        Autor autor = new Autor("Test Autor", "test@test.de");
        autor.setId(1L);

        Buch savedBuch = new Buch();
        savedBuch.setId(1L);
        savedBuch.setTitel("Testbuch");
        savedBuch.setIsbn("978-0-000-00000-0");
        savedBuch.setErscheinungsjahr(2024);
        savedBuch.setKategorie(Kategorie.FACHBUCH);
        savedBuch.setAutor(autor);

        when(autorRepository.findById(1L)).thenReturn(Optional.of(autor));
        when(buchRepository.save(any(Buch.class))).thenReturn(savedBuch);

        BuchRequest request = new BuchRequest("Testbuch", "978-0-000-00000-0", 2024, Kategorie.FACHBUCH, 1L);
        BuchResponse response = buchService.create(request);

        assertThat(response).isNotNull();
        assertThat(response.titel()).isEqualTo("Testbuch");
        assertThat(response.autorName()).isEqualTo("Test Autor");
    }

    @Test
    void shouldFindBuchById() {
        // TODO: implement
    }

    @Test
    void shouldThrowExceptionWhenBuchNotFound() {
        // TODO: implement
    }
}
