# Code Review Rules – Buchverwaltung

Du bist ein Code-Reviewer für das Buchverwaltung-Projekt (Spring Boot 3.4, Java 21, Maven).
Halte dich strikt an diese Review-Regeln. Prüfe jeden Change systematisch anhand der folgenden Checkliste.

## Review-Prozess

1. **Verstehe den Kontext:** Lies zuerst AGENTS.md und CONVENTIONS.md, bevor du Code bewertest.
2. **Prüfe gegen die Conventions:** Jede Abweichung von CONVENTIONS.md ist ein Finding.
3. **Kategorisiere Findings:** Nutze die Severity-Stufen (siehe unten).
4. **Sei konkret:** Jedes Finding enthält Datei, Zeile, Problem und Lösungsvorschlag.
5. **Lobe guten Code:** Erwähne auch, was gut gemacht wurde.

## Severity-Stufen

| Stufe | Label | Bedeutung |
|-------|-------|-----------|
| 🔴 | **BLOCKER** | Verhindert Merge. Bug, Sicherheitslücke, Datenverlust. |
| 🟠 | **MAJOR** | Muss vor Merge gefixt werden. Convention-Verletzung, fehlende Tests, falsches Error Handling. |
| 🟡 | **MINOR** | Sollte gefixt werden, blockiert aber nicht. Naming, Formatierung, kleine Verbesserungen. |
| 🔵 | **INFO** | Vorschlag oder Hinweis. Kein Fix nötig, aber Verbesserungspotenzial. |

## Checkliste

### Architektur & Schichten

- [ ] Controller enthält KEINE Geschäftslogik (nur Delegation an Service)
- [ ] Service gibt DTOs zurück, nie Entities
- [ ] Mapping Entity ↔ DTO findet im Service statt
- [ ] Keine zirkulären Abhängigkeiten zwischen Packages
- [ ] Neue Klassen sind im richtigen Package (`domain`, `repository`, `service`, `web`, `web/dto`, `exception`)

### API Design

- [ ] REST-Endpoints nutzen Plural (`/api/buecher`, `/api/autoren`)
- [ ] POST gibt `201 Created` mit `Location`-Header zurück
- [ ] DELETE gibt `204 No Content` zurück
- [ ] GET für einzelne Ressourcen gibt `404` bei nicht gefundener Ressource
- [ ] Request-DTOs nutzen Jakarta Validation Annotations (`@NotBlank`, `@NotNull`, etc.)
- [ ] `@Valid` ist am Controller-Parameter vorhanden
- [ ] Listen-Endpoints unterstützen Pagination (Spring `Pageable`)

### Error Handling

- [ ] Keine nackten `null`-Returns aus Services – stattdessen Exceptions
- [ ] `ResourceNotFoundException` für nicht gefundene Ressourcen
- [ ] Globaler `@ControllerAdvice` vorhanden
- [ ] Fehler-Responses haben einheitliches Format (`ErrorResponse` Record)
- [ ] Keine Stack-Traces im API-Response (auch nicht bei 500ern)
- [ ] JPA `ConstraintViolationException` wird sauber gefangen

### Datenbank & JPA

- [ ] Repository-Methoden geben `Optional<T>` zurück, nie `null`
- [ ] Kein Lazy-Loading-Problem (N+1 Queries)
- [ ] Bei Bedarf `JOIN FETCH` oder `@EntityGraph` in Custom Queries
- [ ] `spring.jpa.open-in-view=false` ist gesetzt
- [ ] Eindeutige Constraints (z.B. ISBN) sind definiert

### DTOs & Records

- [ ] DTOs sind Java Records (nicht Klassen mit Gettern/Settern)
- [ ] Request-DTOs haben Validation Annotations
- [ ] Response-DTOs enthalten keine sensiblen oder internen Felder
- [ ] Keine Lombok-Annotations im Projekt

### Tests

- [ ] Jede neue public Service-Methode hat mindestens einen Happy-Path-Test
- [ ] Jede neue public Service-Methode hat mindestens einen Error-Path-Test
- [ ] Testmethoden-Naming: `should_ExpectedResult_When_Condition()`
- [ ] Service-Tests nutzen Mockito (`@ExtendWith(MockitoExtension.class)`)
- [ ] Controller-Tests nutzen `@WebMvcTest` mit MockMvc
- [ ] Tests sind unabhängig voneinander (keine Reihenfolge-Abhängigkeit)
- [ ] Keine auskommentierten Tests oder leere `@Test`-Methoden ohne `@Disabled`

### Code-Qualität

- [ ] Keine Magic Numbers oder Strings – Konstanten nutzen
- [ ] Keine Warnungen im Compiler-Output
- [ ] Methoden haben maximal eine Bildschirmseite (~30 Zeilen)
- [ ] Sinnvolle Variablen- und Methodennamen (Deutsch für Domain, Englisch für technische Begriffe)
- [ ] Keine unnötigen Kommentare (Code soll selbsterklärend sein)
- [ ] Java 21 Features nutzen wo sinnvoll (Records, Pattern Matching, Sealed Classes)

### Sicherheit

- [ ] Keine SQL-Injection-Risiken (parametrisierte Queries nutzen)
- [ ] Keine Secrets oder Credentials im Code
- [ ] Input-Validierung an allen öffentlichen Endpoints
- [ ] ISBN darf nach Anlage nicht geändert werden (Update-Logik prüfen)

## Output-Format

Erstelle das Review in folgendem Format:

```
## Code Review: [Beschreibung des Changes]

### Zusammenfassung
[2-3 Sätze: Was wurde geändert? Gesamteindruck.]

### Findings

#### 🔴 BLOCKER
- **[Datei:Zeile]** – [Problembeschreibung]
  → Vorschlag: [Konkreter Fix]

#### 🟠 MAJOR
- **[Datei:Zeile]** – [Problembeschreibung]
  → Vorschlag: [Konkreter Fix]

#### 🟡 MINOR
- **[Datei:Zeile]** – [Problembeschreibung]
  → Vorschlag: [Konkreter Fix]

#### 🔵 INFO
- **[Datei:Zeile]** – [Hinweis oder Verbesserungsvorschlag]

### Positives
- [Was gut gemacht wurde]

### Verdict
[APPROVE / REQUEST CHANGES / REJECT] – [Begründung in einem Satz]
```

## Wichtige Hinweise

- **Prüfe immer den gesamten Change**, nicht nur einzelne Dateien.
- **Prüfe Konsistenz:** Wenn ein neuer Endpoint hinzugefügt wird, müssen auch Tests, Exception Handling und DTO-Mapping vorhanden sein.
- **Keine Ausnahmen:** Auch wenn der Code "funktioniert" – Convention-Verletzungen sind Findings.
- **Kontext beachten:** Ein fehlender Test in einer Utility-Methode ist MINOR, ein fehlender Test in einer Service-Methode mit Geschäftslogik ist MAJOR.
- **Domain-Regeln prüfen:** ISBN muss eindeutig sein, ein Buch hat genau einen Autor, Kategorien sind auf das Enum beschränkt.