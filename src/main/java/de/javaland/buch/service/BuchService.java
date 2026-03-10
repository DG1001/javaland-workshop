package de.javaland.buch.service;

import de.javaland.buch.domain.Autor;
import de.javaland.buch.domain.Buch;
import de.javaland.buch.repository.AutorRepository;
import de.javaland.buch.repository.BuchRepository;
import de.javaland.buch.web.dto.BuchRequest;
import de.javaland.buch.web.dto.BuchResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BuchService {

    private final BuchRepository buchRepository;
    private final AutorRepository autorRepository;

    public BuchService(BuchRepository buchRepository, AutorRepository autorRepository) {
        this.buchRepository = buchRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    // Bug 3: N+1 Queries – kein JOIN FETCH, Autor wird lazy nachgeladen
    public List<BuchResponse> findAll() {
        return buchRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BuchResponse findById(Long id) {
        Buch buch = buchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buch nicht gefunden: " + id));
        return mapToResponse(buch);
    }

    @Transactional(readOnly = true)
    // Bug 1: findByIsbn() gibt null zurück wenn nicht gefunden – NPE in mapToResponse!
    public BuchResponse findByIsbn(String isbn) {
        Buch buch = buchRepository.findByIsbn(isbn);
        return mapToResponse(buch);
    }

    public BuchResponse create(BuchRequest request) {
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RuntimeException("Autor nicht gefunden: " + request.autorId()));

        Buch buch = new Buch();
        buch.setTitel(request.titel());
        buch.setIsbn(request.isbn());
        buch.setErscheinungsjahr(request.erscheinungsjahr());
        buch.setKategorie(request.kategorie());
        buch.setAutor(autor);

        return mapToResponse(buchRepository.save(buch));
    }

    public BuchResponse update(Long id, BuchRequest request) {
        Buch buch = buchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Buch nicht gefunden: " + id));

        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RuntimeException("Autor nicht gefunden: " + request.autorId()));

        buch.setTitel(request.titel());
        buch.setIsbn(request.isbn());
        buch.setErscheinungsjahr(request.erscheinungsjahr());
        buch.setKategorie(request.kategorie());
        buch.setAutor(autor);

        return mapToResponse(buchRepository.save(buch));
    }

    public void delete(Long id) {
        buchRepository.deleteById(id);
    }

    private BuchResponse mapToResponse(Buch buch) {
        return new BuchResponse(
                buch.getId(),
                buch.getTitel(),
                buch.getIsbn(),
                buch.getErscheinungsjahr(),
                buch.getKategorie(),
                buch.getAutor().getId(),
                buch.getAutor().getName(),
                buch.getErstelltAm(),
                buch.getAktualisiertAm()
        );
    }
}
