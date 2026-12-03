package DAO;

import Model.Resultat;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.Serializable;
import java.util.List;

/** Couche d'accès à la base MySQL : le CRUD complet. */
public class ResultatDAO implements Serializable {

    private static EntityManagerFactory emf;

    // Créée au premier appel : si MySQL n'était pas démarré, on peut réessayer plus tard.
    private static synchronized EntityManagerFactory emf() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("CalculPU");
        }
        return emf;
    }

    // CREATE : persist() = INSERT
    public void save(Resultat resultat) {
        EntityManager em = emf().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(resultat);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // READ : find() = SELECT ... WHERE id = ?
    public Resultat findById(Long id) {
        EntityManager em = emf().createEntityManager();
        try {
            return em.find(Resultat.class, id);
        } finally {
            em.close();
        }
    }

    // READ : SELECT * FROM resultats
    public List<Resultat> findAll() {
        EntityManager em = emf().createEntityManager();
        try {
            return em.createQuery("SELECT r FROM Resultat r", Resultat.class).getResultList();
        } finally {
            em.close();
        }
    }

    // UPDATE : merge() = UPDATE (l'objet doit contenir l'id)
    public Resultat update(Resultat resultat) {
        EntityManager em = emf().createEntityManager();
        try {
            em.getTransaction().begin();
            Resultat modifie = em.merge(resultat);
            em.getTransaction().commit();
            return modifie;
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    // DELETE : remove() = DELETE FROM resultats WHERE id = ?
    public void delete(Long id) {
        EntityManager em = emf().createEntityManager();
        try {
            em.getTransaction().begin();
            Resultat r = em.find(Resultat.class, id);
            if (r != null) {
                em.remove(r);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
