package ma.projet.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import java.time.LocalDate;

@Entity
@NamedNativeQuery(
        name = "Femme.countEnfantsBetween",
        query = "SELECT COALESCE(SUM(m.nbrEnfant), 0) FROM Mariage m WHERE m.femme_id = :femmeId AND m.dateDebut BETWEEN :d1 AND :d2",
        resultClass = Long.class
)
@NamedQuery(
        name = "Femme.marriedTwiceOrMore",
        query = "SELECT f FROM Femme f WHERE (SELECT COUNT(m) FROM Mariage m WHERE m.femme = f) >= 2"
)
public class Femme extends Personne {
    public Femme() {}
    public Femme(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }
}
