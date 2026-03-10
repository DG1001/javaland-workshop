# Projektspezifikation: JavaLand 2026 Workshop - Buchverwaltung

## Auftrag an Claude Code

Erstelle ein vollständiges Spring Boot 3.4 Projekt für einen Workshop auf der JavaLand 2026.
Das Projekt dient als Übungsgrundlage für den Workshop "Agentic Coding mit Java".
Die Teilnehmer werden mit verschiedenen agentic coding tools (Gemini CLI, OpenCode, Qwen Code, Claude Code) an diesem Projekt arbeiten.

**Wichtig:** Das Projekt enthält **bewusst eingebaute Bugs und Schwächen**, die die Teilnehmer mit Hilfe ihrer KI-Tools finden und fixen sollen. Diese Bugs sind didaktisch gewollt – bitte nicht "aus Versehen" fixen!

## Technologie-Stack

- Java 21
- Spring Boot 3.4.x
- Spring Web, Spring Data JPA, Spring Validation
- H2 In-Memory-Datenbank
- Maven
- Keine Lombok-Abhängigkeit (plain Java, Records für DTOs)
- Keine weiteren externen Dependencies

## Domain: Buchverwaltung (Bibliotheks-API)

Bewusst einfache Domain, damit der Fokus auf dem Tooling liegt, nicht auf der Fachlichkeit.

### Entities

**Buch:**
- id (Long, auto-generated)
- titel (String, nicht leer)
- isbn (String, eindeutig, Format nicht validiert)
- erscheinungsjahr (Integer)
- kategorie (Enum: ROMAN, SACHBUCH, FACHBUCH, KINDERBUCH)
- autor (ManyToOne zu Autor, nicht optional)
- Timestamps: erstelltAm, aktualisiertAm

**Autor:**
- id (Long, auto-generated)
- name (String, nicht leer)
- email (String, optional)
- buecher (OneToMany, mappedBy)

### REST API Endpoints

**Bücher:**
- `GET /api/buecher` – Alle Bücher auflisten
- `GET /api/buecher/{id}` – Buch nach ID
- `GET /api/buecher/isbn/{isbn}` – Buch nach ISBN
- `POST /api/buecher` – Neues Buch anlegen
- `PUT /api/buecher/{id}` – Buch aktualisieren
- `DELETE /api/buecher/{id}` – Buch löschen

**Autoren:**
- `GET /api/autoren` – Alle Autoren auflisten
- `GET /api/autoren/{id}` – Autor nach ID mit Bücherliste

### DTOs (als Java Records)

- `BuchRequest` – für POST/PUT (titel, isbn, erscheinungsjahr, kategorie, autorId)
- `BuchResponse` – für Responses (alle Felder + autorName)
- `AutorRequest` – für POST (name, email)
- `AutorResponse` – für Responses (id, name, email, anzahlBuecher)

## Projektstruktur

```
src/main/java/de/javaland/buch/
├── BuchverwaltungApplication.java
├── domain/
│   ├── Buch.java                  (JPA Entity)
│   ├── Autor.java                 (JPA Entity)
│   └── Kategorie.java            (Enum)
├── repository/
│   ├── BuchRepository.java        (Spring Data JPA)
│   └── AutorRepository.java       (Spring Data JPA)
├── service/
│   ├── BuchService.java           (enthält Bugs!)
│   └── AutorService.java
├── web/
│   ├── BuchController.java        (enthält Bugs!)
│   ├── AutorController.java
│   └── dto/
│       ├── BuchRequest.java       (Record)
│       ├── BuchResponse.java      (Record)
│       ├── AutorRequest.java      (Record)
│       └── AutorResponse.java     (Record)
└── config/
    └── DataInitializer.java       (Testdaten beim Start)

src/main/resources/
└── application.yaml

src/test/java/de/javaland/buch/
├── service/
│   └── BuchServiceTest.java       (unvollständig!)
└── web/
    └── BuchControllerTest.java    (unvollständig!)
```

## Bewusst eingebaute Bugs und Schwächen

### Bug 1: NullPointer in BuchService.findByIsbn()
```java
public BuchResponse findByIsbn(String isbn) {
    Buch buch = buchRepository.findByIsbn(isbn); // gibt null zurück wenn nicht gefunden
    return mapToResponse(buch);                    // NPE!
}
```
Das Repository soll hier bewusst KEIN Optional zurückgeben, sondern direkt `Buch` (also nullable). Der Service prüft nicht auf null.

### Bug 2: Fehlende @Valid Annotation im BuchController
```java
@PostMapping
public ResponseEntity<BuchResponse> create(@RequestBody BuchRequest request) {
    // KEIN @Valid vor @RequestBody!
    // Auch kein manueller Null-Check
    return ResponseEntity.ok(buchService.create(request));
}
```
Die BuchRequest-Record-Klasse soll Jakarta Validation Annotations haben (@NotBlank, @NotNull etc.), aber der Controller nutzt sie nicht wegen fehlendem @Valid.

### Bug 3: N+1 Query Problem in findAll()
```java
public List<BuchResponse> findAll() {
    return buchRepository.findAll().stream()
        .map(this::mapToResponse)  // greift auf buch.getAutor().getName() zu
        .toList();                  // → N+1 Queries!
}
```
Die Autor-Beziehung in Buch ist LAZY (default bei ManyToOne explizit auf LAZY setzen). Kein JOIN FETCH oder EntityGraph definiert.

### Bug 4: Kein globales Exception Handling
- Kein @ControllerAdvice vorhanden
- Keine eigenen Exception-Klassen
- JPA/Hibernate-Fehler (z.B. Unique Constraint auf ISBN) landen als 500 mit Stack-Trace beim Client
- Nicht gefundene Ressourcen geben keine saubere 404-Response

### Bug 5: Unvollständige Tests
BuchServiceTest.java soll enthalten:
- Einen funktionierenden Test (z.B. shouldCreateBuch)
- Zwei Test-Methoden die nur `// TODO: implement` enthalten
- Fehlende Tests für Error-Cases

BuchControllerTest.java soll enthalten:
- Einen @WebMvcTest mit einem funktionierenden GET-Test
- Fehlende Tests für POST, PUT, DELETE

### Bug 6: create() gibt 200 statt 201 zurück
```java
return ResponseEntity.ok(buchService.create(request)); // sollte .created() mit Location-Header sein
```

## Testdaten (DataInitializer)

Erstelle einen CommandLineRunner der beim Start folgende Daten anlegt:

- Autor: "Patrick Süskind", email: null
  - Buch: "Das Parfum", ISBN "978-3-257-22800-7", 1985, ROMAN
- Autor: "Michael Ende", email: null
  - Buch: "Die unendliche Geschichte", ISBN "978-3-522-20260-3", 1979, KINDERBUCH
  - Buch: "Momo", ISBN "978-3-522-20250-4", 1973, KINDERBUCH
- Autor: "Martin Kleppmann", email: "martin@kleppmann.com"
  - Buch: "Designing Data-Intensive Applications", ISBN "978-1-449-37332-0", 2017, FACHBUCH

## application.yaml

```yaml
spring:
  application:
    name: buchverwaltung
  datasource:
    url: jdbc:h2:mem:buchdb
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    open-in-view: false
  h2:
    console:
      enabled: true
      path: /h2-console

server:
  port: 8080
```

## Context-Dateien (NICHT Teil des Java-Codes)

Erstelle diese Dateien im Projekt-Root. Sie sind das Herzstück des Workshops – sie zeigen, wie Context-Dateien die Qualität von agentic coding verbessern.

### CONVENTIONS.md

```markdown
# Coding Conventions - Buchverwaltung

## Architektur
- Schichtenarchitektur: web → service → repository
- Controller enthalten KEINE Geschäftslogik
- Services geben immer DTOs zurück, nie Entities
- Mapping Entity ↔ DTO findet im Service statt

## Error Handling
- Eigene Exception-Klassen im Package `exception`
- ResourceNotFoundException für nicht gefundene Ressourcen (→ HTTP 404)
- Globaler @ControllerAdvice für einheitliche Fehler-Responses
- Fehler-Response als einfaches Record: ErrorResponse(status, message, timestamp)

## Datenbank
- Keine Lombok-Annotations, plain Java
- DTOs als Java Records
- Repository-Methoden geben Optional<T> zurück, nie null
- Lazy Loading vermeiden: JOIN FETCH in Custom Queries

## Tests
- Unit-Tests für Services mit Mockito (@ExtendWith(MockitoExtension.class))
- Integration-Tests für Controller mit @WebMvcTest
- Testmethoden-Naming: should_ExpectedResult_When_Condition()
- Jede public Service-Methode braucht mindestens Happy-Path und Error-Path Test

## API Design
- REST-Endpoints nutzen Plural: /api/buecher, /api/autoren
- POST gibt 201 Created mit Location-Header zurück
- DELETE gibt 204 No Content zurück
- Request-DTOs nutzen Jakarta Validation mit @Valid im Controller
```

### AGENTS.md

```markdown
# Agent Instructions - Buchverwaltung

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
```

### GEMINI.md

Erstelle als Kopie von AGENTS.md (identischer Inhalt). Gemini CLI nutzt GEMINI.md als Context-Datei.

### WORKSHOP.md

```markdown
# 🎯 Agentic Coding mit Java - Workshop-Aufgaben

Willkommen! In diesem Workshop arbeiten wir praktisch mit agentic coding tools.
Der Fokus liegt auf "Context > Code": Wie bringen wir KI-Tools dazu,
wirklich nützliche Arbeit zu leisten?

## Dein Workspace

Im Terminal stehen dir verschiedene Tools zur Verfügung:
- `gemini` – Gemini CLI (Login mit Google Account, kostenlos)
- `opencode` – OpenCode (verschiedene Provider)
- `qwen` – Qwen Code (Login mit Qwen OAuth, kostenlos)
- `aider` – Aider (benötigt eigenen API-Key)
- `claude` – Claude Code (benötigt Anthropic API-Key)

**Empfehlung:** Starte mit `gemini` – niedrigste Hürde, starkes Java-Verständnis.

## Das Projekt

Eine Spring Boot REST API für eine Buchverwaltung.
Starte die App mit `mvn spring-boot:run` und teste:
- http://localhost:8080/api/buecher
- http://localhost:8080/api/autoren
- http://localhost:8080/h2-console

Das Projekt hat **bewusst eingebaute Bugs**. Deine Aufgabe: finde und fixe sie!

---

## Aufgabe 1: Bug Hunting ohne Context (25 Min)

**Vorbereitung:** Benenne die Context-Dateien um:
```bash
mv AGENTS.md _AGENTS.md
mv CONVENTIONS.md _CONVENTIONS.md
mv GEMINI.md _GEMINI.md
```

**Dann:** Öffne dein agentic tool und gib folgenden Prompt:
> "Analysiere das Projekt. Finde Bugs und Code-Qualitätsprobleme. Liste sie auf."

📝 Notiere dir:
- Welche Bugs hat das Tool gefunden?
- Welche hat es übersehen?
- Wie idiomatisch sind die Vorschläge?

---

## Aufgabe 2: Bug Hunting MIT Context (25 Min)

**Vorbereitung:** Stelle die Context-Dateien wieder her:
```bash
mv _AGENTS.md AGENTS.md
mv _CONVENTIONS.md CONVENTIONS.md
mv _GEMINI.md GEMINI.md
```

**Dann:** Gleicher Prompt, gleiches Tool:
> "Analysiere das Projekt. Finde Bugs und Code-Qualitätsprobleme. Liste sie auf."

📝 Vergleiche:
- Findet das Tool jetzt mehr/andere Bugs?
- Sind die Vorschläge näher an den Conventions?
- Referenziert das Tool die Context-Dateien?

**Diskussionspunkt:** Was hat sich durch den Context geändert?

---

## Aufgabe 3: Feature entwickeln (45 Min)

Erweitere die API um einen Such-Endpoint:

```
GET /api/buecher/suche?titel=parfum&kategorie=ROMAN&seite=0&groesse=10
```

Prompt-Vorschlag:
> "Implementiere einen Such-Endpoint für Bücher. Man soll nach Titel
> (enthält, case-insensitive) und optional nach Kategorie filtern können.
> Das Ergebnis soll paginiert sein. Schreibe auch Tests dazu."

📝 Achte darauf:
- Hält sich der Agent an die Conventions?
- Nutzt er Records für DTOs?
- Gibt er sinnvolle Tests?
- Wie geht er mit der Pagination um?

---

## Aufgabe 4: Exception Handling nachrüsten (30 Min)

Prompt-Vorschlag:
> "Das Projekt hat kein globales Exception Handling. Implementiere
> einen @ControllerAdvice mit sauberen Fehler-Responses gemäß
> den Conventions. Erstelle die nötigen Exception-Klassen."

📝 Achte darauf:
- Erstellt der Agent eine ResourceNotFoundException?
- Fängt er auch Validation-Fehler und JPA ConstraintViolations ab?
- Passt er die bestehenden Services an (z.B. Exceptions werfen statt null)?

---

## Aufgabe 5: Freestyle (offenes Ende)

Eigene Ideen ausprobieren:
- Tests vervollständigen
- Autor-CRUD vervollständigen
- OpenAPI/Swagger-Doku generieren lassen
- Docker-Setup erstellen
- Der Kreativität sind keine Grenzen gesetzt!

---

## Diskussion zum Abschluss

- Wo hat euch Context am meisten geholfen?
- Welche Unterschiede zwischen den Tools habt ihr bemerkt?
- Was würdet ihr morgen in eurem Team ausprobieren?
- Wie integriert ihr agentic coding in bestehende Prozesse?
```

## Zusammenfassung: Was Claude Code jetzt tun soll

1. Erstelle das Maven-Projekt mit allen Java-Dateien gemäß der Struktur oben
2. Baue die beschriebenen Bugs **exakt wie spezifiziert** ein – nicht fixen!
3. Erstelle die unvollständigen Tests wie beschrieben
4. Erstelle die Context-Dateien (CONVENTIONS.md, AGENTS.md, GEMINI.md, WORKSHOP.md) im Projekt-Root
5. Erstelle die application.yaml
6. Stelle sicher, dass `mvn compile` fehlerfrei durchläuft
7. Stelle sicher, dass `mvn spring-boot:run` die App startet und die Testdaten geladen werden
8. Die vorhandenen Tests sollen GRÜN sein (die TODOs sind leere Methodenrümpfe, keine fehlschlagenden Tests)

Das Projekt soll "echt" aussehen – kein Spielzeug, aber auch nicht overengineered.
Echte Klassen, echte Patterns, echte (aber bewusste) Fehler.