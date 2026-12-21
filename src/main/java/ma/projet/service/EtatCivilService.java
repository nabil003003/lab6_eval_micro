package ma.projet.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class EtatCivilService {
    public List<Mariage> getEpousesBetween(Homme h, LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "SELECT m FROM Mariage m JOIN FETCH m.femme WHERE m.homme.id = :hid AND m.dateDebut BETWEEN :d1 AND :d2",
                    Mariage.class
            ).setParameter("hid", h.getId()).setParameter("d1", d1).setParameter("d2", d2).list();
        }
    }

    public long countEnfantsOfFemmeBetween(Femme f, LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Long val = s.createNamedQuery("Femme.countEnfantsBetween", Long.class)
                    .setParameter("femmeId", f.getId())
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getSingleResult();
            return val == null ? 0L : val;
        }
    }

    public List<Femme> getFemmesMarriedTwiceOrMore() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Femme.marriedTwiceOrMore", Femme.class).list();
        }
    }

    public long countHommesMarriedToFourWomen(LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Homme> hommeRoot = cq.from(Homme.class);

            Subquery<Long> sub = cq.subquery(Long.class);
            Root<Mariage> mRoot = sub.from(Mariage.class);
            sub.select(cb.count(mRoot))
                    .where(
                            cb.equal(mRoot.get("homme"), hommeRoot),
                            cb.between(mRoot.get("dateDebut"), d1, d2)
                    );
            cq.select(cb.count(hommeRoot)).where(cb.equal(sub, 4L));
            return s.createQuery(cq).getSingleResult();
        }
    }

    public List<Mariage> getMariagesOfHomme(Homme h) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "SELECT m FROM Mariage m JOIN FETCH m.femme WHERE m.homme.id = :hid ORDER BY m.dateDebut",
                    Mariage.class
            ).setParameter("hid", h.getId()).list();
        }
    }
}
