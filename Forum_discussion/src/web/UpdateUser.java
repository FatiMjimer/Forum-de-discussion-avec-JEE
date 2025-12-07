package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Dao.UtilisateurDao;
import model.Utilisateur;

/**
 * Servlet implementation class UpdateUser
 */
@WebServlet("/UpdateUser")
public class UpdateUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateUser() {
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
	    String nomUtilisateur = request.getParameter("name");
	    String password = request.getParameter("password");
	    int id = Integer.parseInt(request.getParameter("id"));
	    
	    // Utilisez votre DAO pour mettre à jour l'utilisateur dans la base de données
	    UtilisateurDao utilisateurDao = new UtilisateurDao();
	    utilisateurDao.updateUser(email, nomUtilisateur, password, id);
	    
	    Utilisateur utilisateur = utilisateurDao.getUserById(id);
	    HttpSession session = request.getSession();
	    session.setAttribute("utilisateur", utilisateur);
	    // Rediriger vers une page de confirmation ou une autre page appropriée
	    response.sendRedirect("index.jsp");
	}


}
