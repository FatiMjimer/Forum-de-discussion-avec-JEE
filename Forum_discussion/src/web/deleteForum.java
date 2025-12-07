package web;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.ForumDao;

/**
 * Servlet implementation class deleteForum
 */
@WebServlet("/deleteForum")
public class deleteForum extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteForum() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String idParam = request.getParameter("id");
	    if (idParam != null && !idParam.isEmpty()) {
	        try {
	     	        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
	     	        EntityManager em = emf.createEntityManager();
	     	        em.getTransaction().begin();
	            int id = Integer.parseInt(idParam);
	            ForumDao forumDAO = new ForumDao();
	            forumDAO.deleteForumById(id);
	            em.getTransaction().commit(); 
	            response.sendRedirect("page-single-user.jsp");
		       
	        } catch (NumberFormatException e) {
	            // Gérer l'exception si la conversion de la chaîne en entier échoue
	            // Vous pouvez enregistrer cette exception dans un fichier journal ou envoyer un message d'erreur à l'utilisateur
	            e.printStackTrace();
	        }
	    }
	    
	    // Redirigez vers la page appropriée après la suppression
	}



}
