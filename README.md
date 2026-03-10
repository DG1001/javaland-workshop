# Agentic Coding mit Java - Workshop-Aufgaben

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

Notiere dir:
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

Vergleiche:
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

Achte darauf:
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

Achte darauf:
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
