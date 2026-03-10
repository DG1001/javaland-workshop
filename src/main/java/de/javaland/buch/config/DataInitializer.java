package de.javaland.buch.config;

import de.javaland.buch.domain.Autor;
import de.javaland.buch.domain.Buch;
import de.javaland.buch.domain.Kategorie;
import de.javaland.buch.repository.AutorRepository;
import de.javaland.buch.repository.BuchRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final BuchRepository buchRepository;

    public DataInitializer(AutorRepository autorRepository, BuchRepository buchRepository) {
        this.autorRepository = autorRepository;
        this.buchRepository = buchRepository;
    }

    @Override
    public void run(String... args) {
        // Autor: Patrick Süskind
        Autor suskind = new Autor("Patrick Süskind", null);
        autorRepository.save(suskind);

        Buch parfum = new Buch();
        parfum.setTitel("Das Parfum");
        parfum.setIsbn("978-3-257-22800-7");
        parfum.setErscheinungsjahr(1985);
        parfum.setKategorie(Kategorie.ROMAN);
        parfum.setAutor(suskind);
        buchRepository.save(parfum);

        // Autor: Michael Ende
        Autor ende = new Autor("Michael Ende", null);
        autorRepository.save(ende);

        Buch unendlicheGeschichte = new Buch();
        unendlicheGeschichte.setTitel("Die unendliche Geschichte");
        unendlicheGeschichte.setIsbn("978-3-522-20260-3");
        unendlicheGeschichte.setErscheinungsjahr(1979);
        unendlicheGeschichte.setKategorie(Kategorie.KINDERBUCH);
        unendlicheGeschichte.setAutor(ende);
        buchRepository.save(unendlicheGeschichte);

        Buch momo = new Buch();
        momo.setTitel("Momo");
        momo.setIsbn("978-3-522-20250-4");
        momo.setErscheinungsjahr(1973);
        momo.setKategorie(Kategorie.KINDERBUCH);
        momo.setAutor(ende);
        buchRepository.save(momo);

        // Autor: Martin Kleppmann
        Autor kleppmann = new Autor("Martin Kleppmann", "martin@kleppmann.com");
        autorRepository.save(kleppmann);

        Buch ddia = new Buch();
        ddia.setTitel("Designing Data-Intensive Applications");
        ddia.setIsbn("978-1-449-37332-0");
        ddia.setErscheinungsjahr(2017);
        ddia.setKategorie(Kategorie.FACHBUCH);
        ddia.setAutor(kleppmann);
        buchRepository.save(ddia);

        System.out.println("✓ Testdaten geladen: 3 Autoren, 4 Bücher");
    }
}
