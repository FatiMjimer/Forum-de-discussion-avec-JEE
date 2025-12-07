package Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import model.Catégorie;



public class CatégorieDao {
	  private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
	    private EntityManager em = emf.createEntityManager();

	    public List<Catégorie> getAllCategories() {
	        TypedQuery<Catégorie> query = em.createQuery("SELECT c FROM Catégorie c", Catégorie.class);
	        return query.getResultList();
	    }
	    public List<Catégorie> getCategoriesByName(String nom) {
	    	TypedQuery<Catégorie> query = em.createQuery("SELECT c FROM Catégorie c WHERE c.nom = :nom", Catégorie.class);
	        query.setParameter("nom", nom);
	        return query.getResultList();
	    }
	    public Catégorie getCategorieById(int id) {
	        TypedQuery<Catégorie> query = em.createQuery("SELECT c FROM Catégorie c WHERE c.id = :id", Catégorie.class);
	        query.setParameter("id", id);
	        List<Catégorie> result = query.getResultList();
	        if (!result.isEmpty()) {
	            return result.get(0);
	        } else {
	            // Gérer le cas où aucune catégorie n'est trouvée pour l'ID spécifié
	            return null; // Ou lancez une exception appropriée selon votre logique d'application
	        }
	    }

}
