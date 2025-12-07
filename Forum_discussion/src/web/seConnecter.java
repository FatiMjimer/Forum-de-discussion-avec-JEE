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
import javax.servlet.http.HttpSession;

import Dao.UtilisateurDao;
import model.Utilisateur;


/**
 * Servlet implementation class seConnecter
 */
@WebServlet("/seConnecter")
public class seConnecter extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public seConnecter() {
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
		
		 String email = request.getParameter("email");
		    String password = request.getParameter("password");
		   
		    UtilisateurDao utilisateurDao = new UtilisateurDao();
		    Utilisateur utilisateur = utilisateurDao.getByEmail(email);
		    
		    if (utilisateur != null && utilisateur.getPassword().equals(password)) {
		        // Stocker l'utilisateur dans la session
		        HttpSession session = request.getSession();
		        session.setAttribute("utilisateur", utilisateur);
		        
		        response.sendRedirect("index.jsp");
		    } else {
		        response.sendRedirect("page-signup.jsp");
		    }
		    }

}
