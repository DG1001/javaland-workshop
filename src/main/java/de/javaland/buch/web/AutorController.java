package de.javaland.buch.web;

import de.javaland.buch.service.AutorService;
import de.javaland.buch.web.dto.AutorRequest;
import de.javaland.buch.web.dto.AutorResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autoren")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<AutorResponse> findAll() {
        return autorService.findAll();
    }

    @GetMapping("/{id}")
    public AutorResponse findById(@PathVariable Long id) {
        return autorService.findById(id);
    }

    @PostMapping
    public ResponseEntity<AutorResponse> create(@Valid @RequestBody AutorRequest request) {
        return ResponseEntity.status(201).body(autorService.create(request));
    }
}
