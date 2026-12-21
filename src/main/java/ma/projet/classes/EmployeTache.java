package ma.projet.classes;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class EmployeTache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDate dateDebutReelle;
    private LocalDate dateFinReelle;

    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @ManyToOne
    @JoinColumn(name = "tache_id")
    private Tache tache;

    public EmployeTache() {}
    public EmployeTache(LocalDate dateDebutReelle, LocalDate dateFinReelle, Employe employe, Tache tache) {
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
        this.employe = employe;
        this.tache = tache;
    }

    public int getId() { return id; }
    public LocalDate getDateDebutReelle() { return dateDebutReelle; }
    public LocalDate getDateFinReelle() { return dateFinReelle; }
    public Employe getEmploye() { return employe; }
    public Tache getTache() { return tache; }
}
