package de.javaland.buch.web;

import de.javaland.buch.service.BuchService;
import de.javaland.buch.web.dto.BuchRequest;
import de.javaland.buch.web.dto.BuchResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buecher")
public class BuchController {

    private final BuchService buchService;

    public BuchController(BuchService buchService) {
        this.buchService = buchService;
    }

    @GetMapping
    public List<BuchResponse> findAll() {
        return buchService.findAll();
    }

    @GetMapping("/{id}")
    public BuchResponse findById(@PathVariable Long id) {
        return buchService.findById(id);
    }

    @GetMapping("/isbn/{isbn}")
    public BuchResponse findByIsbn(@PathVariable String isbn) {
        return buchService.findByIsbn(isbn);
    }

    @PostMapping
    // Bug 2: Fehlendes @Valid – Validierung der BuchRequest greift nicht!
    // Bug 6: ResponseEntity.ok() statt ResponseEntity.created() mit Location-Header
    public ResponseEntity<BuchResponse> create(@RequestBody BuchRequest request) {
        return ResponseEntity.ok(buchService.create(request));
    }

    @PutMapping("/{id}")
    public BuchResponse update(@PathVariable Long id, @RequestBody BuchRequest request) {
        return buchService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        buchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
