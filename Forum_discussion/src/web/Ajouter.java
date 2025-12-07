package web;



import javax.persistence.EntityManager; 
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import model.Catégorie;
import model.Forum;
import model.Keyword;
import model.Utilisateur;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

/**
 * Servlet implementation class Ajouter
 */
@WebServlet("/Ajouter")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,  // 1 MB
	    maxFileSize = 1024 * 1024 * 10,   // 10 MB
	    maxRequestSize = 1024 * 1024 * 50 // 50 MB
	)
public class Ajouter extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Ajouter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
    }






	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Utilisateur utilisateurConnecte = (Utilisateur) request.getSession().getAttribute("utilisateur");

        String titre = request.getParameter("titre");
        String type = request.getParameter("type");
        String message = request.getParameter("message");
        String categorieNom = request.getParameter("categorie");
        String motsClesString = request.getParameter("motsCles");
        
        Part filePart = request.getPart("importation");
        InputStream inputStream = filePart.getInputStream();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096]; // Taille du buffer de lecture

        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }

        byte[] importation = outputStream.toByteArray();

        // Fermeture des flux
        inputStream.close();
        outputStream.close();

        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
            EntityManager em = emf.createEntityManager();
            em.getTransaction().begin();

            TypedQuery<Catégorie> query = em.createQuery("SELECT c FROM Catégorie c WHERE c.nom = :nom", Catégorie.class);
            query.setParameter("nom", categorieNom);
            Catégorie categorie = query.getSingleResult();

            Forum f = new Forum();
            f.setTitre(titre);
            f.setTypeSujet(type);
            f.setCorpsSujet(message);
            f.setImportation(importation);
            f.setCatégorie(categorie);
            f.setUtilisateur(utilisateurConnecte);

            String[] motsClesArray = motsClesString.split(",");
            List<Keyword> motsClesList = new ArrayList<>();
            for (String motCle : motsClesArray) {
                Keyword keyword = new Keyword();
                keyword.setNom(motCle.trim());
                keyword.setForum(f);
                keyword.setCatégorie(categorie); 
                motsClesList.add(keyword);
            }
            f.setKeywords(motsClesList); 

            em.persist(f);
            for (Keyword keyword : motsClesList) {
                em.persist(keyword);
            }
            
            em.getTransaction().commit(); 
            response.sendRedirect("index.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors de l'insertion dans la base de données");
        } 
	}

}
