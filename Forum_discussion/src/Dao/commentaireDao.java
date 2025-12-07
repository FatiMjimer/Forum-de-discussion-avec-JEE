package Dao;


import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import model.Commentaire;

public class commentaireDao {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");

    public void addCommentaire(Commentaire commentaire) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(commentaire);
            et.commit();
        } catch (Exception e) {
            if (et != null && et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Commentaire> getAllCommentaires() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Commentaire> query = em.createQuery("SELECT c FROM Commentaire c", Commentaire.class);
        List<Commentaire> commentaires = query.getResultList();
        em.close();
        return commentaires;
    }

    public Commentaire getCommentaireById(int commentaireId) {
        EntityManager em = emf.createEntityManager();
        Commentaire commentaire = em.find(Commentaire.class, commentaireId);
        em.close();
        return commentaire;
    }

    public void deleteCommentaire(int commentaireId) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            Commentaire commentaire = em.find(Commentaire.class, commentaireId);
            em.remove(commentaire);
            et.commit();
        } catch (Exception e) {
            if (et != null && et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
