package web;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import model.Commentaire;
import model.Forum;
import model.Utilisateur;

@WebServlet("/AjoutComment")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,  // 1 MB
	    maxFileSize = 1024 * 1024 * 50 // 50 MB
	)
public class AjoutComment extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AjoutComment() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Utilisateur utilisateurConnecte = (Utilisateur) request.getSession().getAttribute("utilisateur");
        String message = request.getParameter("message");
        int forumId = Integer.parseInt(request.getParameter("forumId"));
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

            Commentaire commentaire = new Commentaire();
            commentaire.setMessage(message);
            commentaire.setImportation(importation);

            Forum forum = em.find(Forum.class, forumId);
            commentaire.setForum(forum);

            // Définir l'utilisateur comme propriétaire du commentaire
            commentaire.setUtilisateur(utilisateurConnecte);

            em.persist(commentaire);   
            em.getTransaction().commit(); 
            response.sendRedirect("index.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors de l'insertion dans la base de données");
        } 
    }
}
