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

import Dao.UtilisateurDao;
import model.Utilisateur;

/**
 * Servlet implementation class Ajoutuser
 */
@WebServlet("/Ajoutuser")
public class Ajoutuser extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Ajoutuser() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Forum_discussion");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNomUtilisateur(username);
        utilisateur.setEmail(email);
        utilisateur.setPassword(password);
        
        em.persist(utilisateur);   
        em.getTransaction().commit(); 
        response.sendRedirect("page-login.jsp");
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
