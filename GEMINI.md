# Agent Instructions - Buchverwaltung Workshop

## Projekt-Kontext
Spring Boot 3.4 Bibliotheksverwaltung mit REST API.
H2 In-Memory-Datenbank, Java 21, Maven.

## Domain-Regeln
- Ein Buch hat genau einen Autor (ManyToOne)
- ISBN ist eindeutig und darf nach Anlage nicht geändert werden
- Kategorien: ROMAN, SACHBUCH, FACHBUCH, KINDERBUCH
- Ein Autor kann mehrere Bücher haben

## Build & Run
- `mvn spring-boot:run` startet auf http://localhost:8080
- `mvn test` führt Tests aus
- H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:buchdb, kein Passwort)

## Coding-Style
Siehe CONVENTIONS.md für alle Regeln.

## Bekannte Probleme
1. BuchService.findByIsbn() prüft nicht auf null → NullPointerException
2. BuchController.create() fehlt @Valid → Validierung greift nicht
3. findAll() hat N+1 Query-Problem (Autor wird lazy nachgeladen)
4. Kein globales Exception Handling → Stack-Traces im Response
5. Tests sind unvollständig
6. POST /api/buecher gibt 200 statt 201 zurück
