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
