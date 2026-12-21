package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class ProduitService extends AbstractDaoService<Produit> {
    public ProduitService() {
        super(Produit.class);
    }

    public List<Produit> findByCategorie(Categorie c) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Produit p WHERE p.categorie.id = :cid", Produit.class)
                    .setParameter("cid", c.getId()).list();
        }
    }

    public List<Produit> findOrderedBetween(LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "SELECT DISTINCT l.produit FROM LigneCommandeProduit l WHERE l.commande.date BETWEEN :d1 AND :d2",
                    Produit.class
            ).setParameter("d1", d1).setParameter("d2", d2).list();
        }
    }

    public List<LigneCommandeProduit> findLinesByCommande(Commande cmd) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "SELECT l FROM LigneCommandeProduit l JOIN FETCH l.produit WHERE l.commande.id = :cid",
                    LigneCommandeProduit.class
            ).setParameter("cid", cmd.getId()).list();
        }
    }

    public List<Produit> findPriceGreaterThan(float minPrix) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Produit.findByPrixGreaterThan", Produit.class)
                    .setParameter("prix", minPrix).list();
        }
    }
}
