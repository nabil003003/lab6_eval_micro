package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class ProjetService extends AbstractDaoService<Projet> {
    public ProjetService() { super(Projet.class); }

    public List<Tache> findPlannedTasks(Projet p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Tache t WHERE t.projet.id = :pid", Tache.class)
                    .setParameter("pid", p.getId()).list();
        }
    }

    public List<EmployeTache> findCompletedTasks(Projet p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "SELECT et FROM EmployeTache et JOIN FETCH et.tache WHERE et.tache.projet.id = :pid",
                    EmployeTache.class
            ).setParameter("pid", p.getId()).list();
        }
    }

    public List<Tache> findTasksPriceOver(double minPrix) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Tache.findByPrixGreaterThan", Tache.class)
                    .setParameter("prix", minPrix).list();
        }
    }

    public List<Tache> findTasksBetween(LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Tache t WHERE t.dateDebut BETWEEN :d1 AND :d2", Tache.class)
                    .setParameter("d1", d1).setParameter("d2", d2).list();
        }
    }

    public List<Projet> findByManager(Employe e) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Projet p WHERE p.chefDeProjet.id = :eid", Projet.class)
                    .setParameter("eid", e.getId()).list();
        }
    }
}
