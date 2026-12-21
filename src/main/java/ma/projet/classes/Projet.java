package ma.projet.classes;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Projet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @ManyToOne
    @JoinColumn(name = "chef_id")
    private Employe chefDeProjet;

    public Projet() {}
    public Projet(String nom, LocalDate dateDebut, LocalDate dateFin, Employe chefDeProjet) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.chefDeProjet = chefDeProjet;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public LocalDate getDateDebut() { return dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public Employe getChefDeProjet() { return chefDeProjet; }
}
