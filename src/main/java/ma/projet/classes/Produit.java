package ma.projet.classes;

import jakarta.persistence.*;

@Entity
@NamedQuery(name = "Produit.findByPrixGreaterThan", query = "SELECT p FROM Produit p WHERE p.prix > :prix")
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String reference;
    private float prix;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    public Produit() {}
    public Produit(String reference, float prix, Categorie categorie) {
        this.reference = reference;
        this.prix = prix;
        this.categorie = categorie;
    }

    public int getId() { return id; }
    public String getReference() { return reference; }
    public float getPrix() { return prix; }
    public Categorie getCategorie() { return categorie; }
}
