package de.javaland.buch.repository;

import de.javaland.buch.domain.Buch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BuchRepository extends JpaRepository<Buch, Long> {

    // Bug 1: Gibt Buch zurück (nullable), kein Optional – der Service prüft nicht auf null
    Buch findByIsbn(String isbn);

    Optional<Buch> findById(Long id);
}
