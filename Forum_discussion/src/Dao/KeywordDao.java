package Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import model.Keyword;

public class KeywordDao {
	  private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
	    private EntityManager em = emf.createEntityManager();

	    public List<Keyword> getAllkeyword() {
	        TypedQuery<Keyword> query = em.createQuery("SELECT k FROM Keyword k", Keyword.class);
	        return query.getResultList();
	    }
	    
}
