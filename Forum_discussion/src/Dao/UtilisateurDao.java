package Dao;

import java.util.List; 
import javax.persistence.Query;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.hibernate.Transaction;

import model.Forum;
import model.Utilisateur;

public class UtilisateurDao {
    
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
    private EntityManager em = emf.createEntityManager();
    
    public Utilisateur getByEmail(String email) {
        TypedQuery<Utilisateur> query = em.createQuery("SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class);
        query.setParameter("email", email);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null; 
        }
    }
    public List<Utilisateur> getAllUsers() {
        TypedQuery<Utilisateur> query = em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class);
        return query.getResultList();
    }
    

    public void updateUser(String email, String nomUtilisateur, String password, int id) {
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Query query = em.createQuery("UPDATE Utilisateur u SET u.email = :email, u.nomUtilisateur = :nomUtilisateur, u.password = :password WHERE u.id = :id");
            query.setParameter("email", email);
            query.setParameter("nomUtilisateur", nomUtilisateur);
            query.setParameter("password", password);
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Utilisateur getUserById(int id) {
        TypedQuery<Utilisateur> query = em.createQuery("SELECT u FROM Utilisateur u WHERE u.id = :id", Utilisateur.class);
        query.setParameter("id", id);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
