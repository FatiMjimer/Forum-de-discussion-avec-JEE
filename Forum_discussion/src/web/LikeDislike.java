package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Dao.ForumDao;

/**
 * Servlet implementation class LikeDislike
 */
@WebServlet("/LikeDislike")
public class LikeDislike extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LikeDislike() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Récupérer l'ID du message à liker ou disliker depuis la requête
        int messageId = Integer.parseInt(request.getParameter("messageId"));
        String action = request.getParameter("action");

        // Ici, vous devriez mettre en œuvre la logique pour incrémenter/decrementer le nombre de likes/dislikes
        if ("like".equals(action)) {
            // Code pour incrémenter le nombre de likes du message d'ID messageId
            ForumDao forumDao = new ForumDao(); // Remplacez ForumDao par le nom de votre DAO
            forumDao.incrementLikes(messageId);
        } else if ("dislike".equals(action)) {
            // Code pour incrémenter le nombre de dislikes du message d'ID messageId
            ForumDao forumDao = new ForumDao(); // Remplacez ForumDao par le nom de votre DAO
            forumDao.incrementDislikes(messageId);
        }

        // Rediriger vers la page précédente ou une autre page appropriée
        response.sendRedirect(request.getHeader("referer"));
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
