package de.javaland.buch.service;

import de.javaland.buch.domain.Autor;
import de.javaland.buch.repository.AutorRepository;
import de.javaland.buch.web.dto.AutorRequest;
import de.javaland.buch.web.dto.AutorResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    public List<AutorResponse> findAll() {
        return autorRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AutorResponse findById(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor nicht gefunden: " + id));
        return mapToResponse(autor);
    }

    public AutorResponse create(AutorRequest request) {
        Autor autor = new Autor(request.name(), request.email());
        return mapToResponse(autorRepository.save(autor));
    }

    private AutorResponse mapToResponse(Autor autor) {
        return new AutorResponse(
                autor.getId(),
                autor.getName(),
                autor.getEmail(),
                autor.getBuecher().size()
        );
    }
}
