package Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import model.Catégorie;
import model.Forum;
import model.Keyword;

public class ForumDao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
    private EntityManager em = emf.createEntityManager();

    public List<Forum> getAllForums() {
        TypedQuery<Forum> query = em.createQuery("SELECT F FROM Forum F", Forum.class);
        return query.getResultList();
    }
    public List<Forum> getForumById(int id) {
    	TypedQuery<Forum> query = em.createQuery("SELECT F FROM Forum F where  F.id = :id", Forum.class);
    	 query.setParameter("id", id);
    	return query.getResultList();
    }
    public List<Forum> getForumByTitre(String nom) {
        TypedQuery<Forum> query = em.createQuery(
            "SELECT f FROM Forum f JOIN f.catégorie c WHERE c.nom LIKE :nom OR f.titre LIKE :nom",
            Forum.class
        );
        query.setParameter("nom", "%" + nom + "%");
        return query.getResultList();
    }

    

    public void incrementLikes(int messageId) {
        try {
            em.getTransaction().begin();
            Forum forum = em.find(Forum.class, messageId);
            forum.setLikes(forum.getLikes() + 1);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void incrementDislikes(int messageId) {
        try {
            em.getTransaction().begin();
            Forum forum = em.find(Forum.class, messageId);
            forum.setDislikes(forum.getDislikes() + 1);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
   
    public void deleteForumById(int id) {
        em.getTransaction().begin();     
        Forum forum = em.find(Forum.class, id);
        List<Keyword> keywords = forum.getKeywords();
        for (Keyword keyword : keywords) {
            em.remove(keyword);
        }   
        em.remove(forum);
        em.getTransaction().commit();
    }

    public List<Forum> getForumsByCategorieId(int categorieId) {
        TypedQuery<Forum> query = em.createQuery(
            "SELECT f FROM Forum f JOIN f.catégorie c WHERE c.id = :categorieId", 
            Forum.class
        );
        query.setParameter("categorieId", categorieId);
        return query.getResultList();
    }

}
