<%@page import="Dao.UtilisateurDao"%>
<%@page import="model.Forum"%>
<%@page import="java.util.List"%>
<%@page import="Dao.ForumDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    ForumDao dao = new ForumDao();
    List<Forum> forums = dao.getAllForums();
    UtilisateurDao daoo = new UtilisateurDao();
    List<Utilisateur> users = daoo.getAllUsers();
    int totalUsers = users.size();
    int totalForums = forums.size();
    int totalLikes = 0;
    for (Forum forum : forums) {
        totalLikes += forum.getLikes();
    }
%>
<html>
<head>
<meta charset="utf-8">
<title>Forum discution</title>
<meta name="keywords" content="HTML5 Template">
<meta name="description" content="Forum - Responsive HTML5 Template">
<meta name="author" content="Forum">
<link rel="shortcut icon" href="favicon/favicon.ico">
<link rel="stylesheet" href="path/to/boxicons.min.css">

<meta name="format-detection" content="telephone=no">
<meta name="viewport"
    content="width=device-width, initial-scale=1, shrink-to-fit=no">
<link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="navbar.jsp"%>
    <main id="tt-pageContent" class="tt-offset-small">
    <div class="container">
        <div class="tt-tab-wrapper">
        <div class="tab-content">
                <div class="tab-pane show fade active" id="tt-tab-01" role="tabpanel">
                    <div class="tt-layout-tab">
                        <div class="tt-wrapper-inner">
                            <h2 class="tt-title">
                               À propos du Forum discussion
                            </h2>
                           Forum_discussion est une communauté de créatifs qui se réunissent pour partager des idées et s'entraider pour réussir. 
                           
                        <div class="table-responsive-sm tt-indent-top">
                            <table class="table-01">
                                <caption>Statistiques du site</caption>
                               
                                <thead>
                                    <tr>
                                        <th>Sujet</th>
                                        <th>Tout le temps</th>
                                       
                                    </tr>
                                </thead>
                                <tbody class="table-zebra">
                                   
                                    <tr>
                                        <td>Des postes</td>
                                        <td><%= totalForums %></td>
                                        
                                    </tr>
                                    <tr>
                                        <td>Utilisateurs</td>
                                        <td><%= totalUsers %></td>
                                       
                                    </tr>
                                    
                                    <tr>
                                        <td>Aime</td>
                                        <td><%= totalLikes %></td>
                                        
                                    </tr>
                                </tbody> 
                            </table>
                        </div>
                    


							<div class="tt-wrapper-inner tt-indent-top">
								<h4 class="tt-title">Contact<br><br></h4>
								
							</div>
							<div class="contact-card-section ptb-100">
        <div class="container">
            <div class="row">
                <div class="col-lg-10 offset-lg-1">
                    <div class="row">
                        <div class="col-md-4 col-sm-6">
                            <div class="contact-card">
                                <i class="bx bx-phone-call"></i>
                                <ul>
                                    <li>
                                    <h4 class="tt-title">Téléphone</h4>
                                        <a href="tel:+145664474574">
                                           +212 (0) 522 24 06 05/42
                                        </a>
                                    </li>                                 
                                </ul>
                            </div>
                        </div>
                        <div class="col-md-4 col-sm-6">
                            <div class="contact-card">
                                <i class="bx bx-mail-send"></i>
                                <ul>
                                    <li>
                                    <h4 class="tt-title">Email</h4>
                                        <a
                                            href="https://templates.hibootstrap.com/cdn-cgi/l/email-protection#b6dfd8d0d9f6dcd9c0dfd398d5d9db">
                                            <span class="__cf_email__"
                                                data-cfemail="6801060e072802071e010d460b0705">contact.international@iga.ac.ma</span>
                                        </a>
                                    </li>
                                    </ul>
                            </div>
                        </div>
                        <div class="col-md-4 col-sm-6 offset-sm-3 offset-md-0">
                            <div class="contact-card">
                                <i class="bx bx-location-plus"></i>
                                <ul>
                               <li>  <h4 class="tt-title">Localisation</h4>
                                   
                                        Place de la gare Casa Voyageurs, Casablanca Maroc.
                                    </li>
               
                                </ul>
                                <br><br>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
							
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</main>

</body>
</html>