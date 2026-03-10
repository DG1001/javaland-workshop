package de.javaland.buch.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "buecher")
public class Buch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titel;

    @Column(unique = true)
    private String isbn;

    private Integer erscheinungsjahr;

    @Enumerated(EnumType.STRING)
    private Kategorie kategorie;

    // Bug 3: Explizit LAZY gesetzt – führt zu N+1 Queries in findAll()
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    private LocalDateTime erstelltAm;

    private LocalDateTime aktualisiertAm;

    public Buch() {
    }

    @PrePersist
    protected void onCreate() {
        erstelltAm = LocalDateTime.now();
        aktualisiertAm = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        aktualisiertAm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getErscheinungsjahr() {
        return erscheinungsjahr;
    }

    public void setErscheinungsjahr(Integer erscheinungsjahr) {
        this.erscheinungsjahr = erscheinungsjahr;
    }

    public Kategorie getKategorie() {
        return kategorie;
    }

    public void setKategorie(Kategorie kategorie) {
        this.kategorie = kategorie;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public LocalDateTime getErstelltAm() {
        return erstelltAm;
    }

    public LocalDateTime getAktualisiertAm() {
        return aktualisiertAm;
    }
}
