package ma.projet.classes;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDate date;

    public Commande() {}
    public Commande(LocalDate date) {
        this.date = date;
    }

    public int getId() { return id; }
    public LocalDate getDate() { return date; }
}
