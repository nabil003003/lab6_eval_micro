package ma.projet;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.classes.*;
import ma.projet.service.AbstractDaoService;
import ma.projet.service.EtatCivilService;
import ma.projet.service.ProduitService;
import ma.projet.service.ProjetService;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EvaluationMain {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static <T> T save(T entity) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(entity);
            tx.commit();
            return entity;
        }
    }

    public static void main(String[] args) {
        try {
            runEx1Stock();
            runEx2Projets();
            runEx3EtatCivil();
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void runEx1Stock() {
        System.out.println("================ EXERCICE 1 : GESTION DE STOCK ================");
        Categorie cat1 = save(new Categorie("INFO", "Informatique"));
        Categorie cat2 = save(new Categorie("BUREAU", "Bureautique"));

        Produit p1 = save(new Produit("ES12", 120f, cat1));
        Produit p2 = save(new Produit("ZR85", 100f, cat1));
        Produit p3 = save(new Produit("EE85", 200f, cat1));
        save(new Produit("CL04", 80f, cat2));

        Commande cmd = save(new Commande(LocalDate.of(2013, 3, 14)));
        save(new LigneCommandeProduit(7, p1, cmd));
        save(new LigneCommandeProduit(14, p2, cmd));
        save(new LigneCommandeProduit(5, p3, cmd));

        ProduitService ps = new ProduitService();
        System.out.println("Commande : " + cmd.getId() + "     Date : 14 Mars 2013");
        System.out.println("Liste des produits :");
        System.out.printf("%-12s %-10s %-10s%n", "Référence", "Prix", "Quantité");
        for (LigneCommandeProduit l : ps.findLinesByCommande(cmd)) {
            System.out.printf("%-12s %-10s %-10d%n", l.getProduit().getReference(), (int) l.getProduit().getPrix() + " DH", l.getQuantite());
        }
        System.out.println("Produits avec prix > 100 DH (NamedQuery) : "
                + ps.findPriceGreaterThan(100f).stream().map(Produit::getReference).toList());
        System.out.println("Produits commandés entre 01/03/2013 et 31/03/2013 : "
                + ps.findOrderedBetween(LocalDate.of(2013, 3, 1), LocalDate.of(2013, 3, 31)).stream().map(Produit::getReference).toList());
    }

    private static void runEx2Projets() {
        System.out.println("\n================ EXERCICE 2 : GESTION DE PROJETS ================");
        Employe chef = save(new Employe("ELAMRANI", "Youssef", "0611223344"));
        Projet proj = save(new Projet("Gestion de stock", LocalDate.of(2013, 1, 14), LocalDate.of(2013, 5, 30), chef));

        Tache t1 = save(new Tache("Analyse", LocalDate.of(2013, 2, 1), LocalDate.of(2013, 2, 20), 1500, proj));
        Tache t2 = save(new Tache("Conception", LocalDate.of(2013, 3, 1), LocalDate.of(2013, 3, 15), 2200, proj));
        Tache t3 = save(new Tache("Développement", LocalDate.of(2013, 4, 1), LocalDate.of(2013, 4, 25), 900, proj));

        save(new EmployeTache(LocalDate.of(2013, 2, 10), LocalDate.of(2013, 2, 20), chef, t1));
        save(new EmployeTache(LocalDate.of(2013, 3, 10), LocalDate.of(2013, 3, 15), chef, t2));
        save(new EmployeTache(LocalDate.of(2013, 4, 10), LocalDate.of(2013, 4, 25), chef, t3));

        ProjetService prs = new ProjetService();
        System.out.println("Projet : " + proj.getId() + "   Nom : " + proj.getNom() + "   Date début : 14 Janvier 2013");
        System.out.printf("%-4s %-16s %-18s %-18s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
        for (EmployeTache et : prs.findCompletedTasks(proj)) {
            System.out.printf("%-4d %-16s %-18s %-18s%n",
                    et.getTache().getId(), et.getTache().getNom(),
                    et.getDateDebutReelle().format(FMT), et.getDateFinReelle().format(FMT));
        }
        System.out.println("Tâches avec prix > 1000 DH (NamedQuery) : "
                + prs.findTasksPriceOver(1000).stream().map(Tache::getNom).toList());
    }

    private static void runEx3EtatCivil() {
        System.out.println("\n================ EXERCICE 3 : ÉTAT CIVIL ================");
        Homme h1 = save(new Homme("SAFI", "SAID", "0600000001", "Casablanca", LocalDate.of(1965, 5, 10)));
        Homme h2 = save(new Homme("BENALI", "KARIM", "0600000002", "Rabat", LocalDate.of(1970, 2, 14)));
        save(new Homme("ALAOUI", "OMAR", "0600000003", "Fès", LocalDate.of(1975, 8, 22)));
        save(new Homme("TAZI", "RACHID", "0600000004", "Tanger", LocalDate.of(1980, 1, 5)));
        save(new Homme("IDRISSI", "AMINE", "0600000005", "Marrakech", LocalDate.of(1985, 6, 30)));

        Femme f1 = save(new Femme("RAMI", "SALIMA", "0610000001", "Casablanca", LocalDate.of(1970, 3, 12)));
        Femme f2 = save(new Femme("ALI", "AMAL", "0610000002", "Casablanca", LocalDate.of(1972, 7, 19)));
        Femme f3 = save(new Femme("ALAOUI", "WAFA", "0610000003", "Casablanca", LocalDate.of(1978, 11, 2)));
        Femme f4 = save(new Femme("ALAMI", "KARIMA", "0610000004", "Casablanca", LocalDate.of(1968, 9, 25)));
        for (int i = 5; i <= 10; i++) {
            save(new Femme("FEMME_" + i, "PRENOM_" + i, "06100000" + i, "Maroc", LocalDate.of(1975 + i, 1, 1)));
        }

        // Mariages de SAID SAFI (4 épouses)
        save(new Mariage(LocalDate.of(1989, 9, 3), LocalDate.of(1990, 9, 3), 0, h1, f4));
        save(new Mariage(LocalDate.of(1990, 9, 3), null, 4, h1, f1));
        save(new Mariage(LocalDate.of(1995, 9, 3), null, 2, h1, f2));
        save(new Mariage(LocalDate.of(2000, 11, 4), null, 3, h1, f3));
        // Remariage de SALIMA RAMI avec KARIM BENALI (>= 2 mariages)
        save(new Mariage(LocalDate.of(2005, 5, 1), null, 1, h2, f1));

        EtatCivilService ecs = new EtatCivilService();
        System.out.println("Nom : " + h1.getNom() + " " + h1.getPrenom());
        List<Mariage> mariages = ecs.getMariagesOfHomme(h1);
        System.out.println("Mariages En Cours :");
        int idx = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %s %s   Date Début : %s   Nbr Enfants : %d%n",
                        idx++, m.getFemme().getNom(), m.getFemme().getPrenom(), m.getDateDebut().format(FMT), m.getNbrEnfant());
            }
        }
        System.out.println("Mariages échoués :");
        idx = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %s %s   Date Début : %s   Date Fin : %s   Nbr Enfants : %d%n",
                        idx++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                        m.getDateDebut().format(FMT), m.getDateFin().format(FMT), m.getNbrEnfant());
            }
        }
        System.out.println("Nombre d'enfants de SALIMA RAMI (1988-2010) [NativeNamedQuery] : "
                + ecs.countEnfantsOfFemmeBetween(f1, LocalDate.of(1988, 1, 1), LocalDate.of(2010, 12, 31)));
        System.out.println("Femmes mariées >= 2 fois [NamedQuery] : "
                + ecs.getFemmesMarriedTwiceOrMore().stream().map(f -> f.getNom() + " " + f.getPrenom()).toList());
        System.out.println("Hommes mariés à 4 femmes (1988-2005) [Criteria API] : "
                + ecs.countHommesMarriedToFourWomen(LocalDate.of(1988, 1, 1), LocalDate.of(2005, 12, 31)));
    }
}
