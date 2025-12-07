<%@page import="model.Forum"%>
<%@page import="Dao.ForumDao"%>
<%@page import="model.Catégorie"%>
<%@page import="java.util.List"%>
<%@page import="Dao.CatégorieDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
	String vNom = request.getParameter("nom");
	ForumDao daoo = new ForumDao();
	List<Forum> forums = daoo.getForumByTitre(vNom);
	CatégorieDao dao = new CatégorieDao();
	List<Catégorie> categorie = dao.getAllCategories();
%>
<html>
<head>
<meta charset="utf-8">
<title>Forum discution</title>
<meta name="keywords" content="HTML5 Template">
<meta name="description" content="Forum - Responsive HTML5 Template">
<meta name="author" content="Forum">
<link rel="shortcut icon" href="favicon/favicon.ico">
<meta name="format-detection" content="telephone=no">
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no">
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<%@ include file="navbar.jsp"%>
	<main id="tt-pageContent">
	<div class="container">

		<div class="tt-topic-list">
			<div class="tt-list-header">
				<div class="tt-col-topic">Sujet</div>
				<div class="tt-col-category">Catégorie</div>
				<div class="tt-col-value hide-mobile">J'aime</div>
				<div class="tt-col-value hide-mobile">N'aime pas</div>
				<div class="tt-col-value hide-mobile">réponses</div>
				<div class="tt-col-value">Date de publication</div>
			</div>
			<%
				for (Forum forum : forums) {
			%>
			<div class="tt-item">
				<div class="tt-col-avatar">
					<svg class="tt-icon">
                <use xlink:href="#icon-ava-f"></use>
            </svg>
				</div>
				<div class="tt-col-description">
					<h6 class="tt-title">
						<a href="page-single-topic.jsp?id=<%=forum.getId()%>"> <svg
								class="tt-icon">
                        <use xlink:href="#icon-pinned"></use>
                    </svg> <%=forum.getTitre()%>
						</a>
					</h6>
					<div class="row align-items-center no-gutters hide-desktope">
						<div class="col-11">
							<ul class="tt-list-badge">
								<li class="show-mobile"><a href="#"><span
										class="tt-color01 tt-badge"><%=forum.getCatégorie().getNom()%></span></a></li>
							</ul>
						</div>
						<div class="col-1 ml-auto show-mobile">
							<div class="tt-value">
								<%-- Utiliser SimpleDateFormat pour formater la date --%>
								<%
									java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd/MM/yy HH:mm");
								%>
								<%-- Afficher la date formatée --%>
								<%=dateFormat.format(forum.getDatePublication())%></div>
						</div>
					</div>
				</div>
				
				<div class="tt-col-category">
					<span class="tt-color01 tt-badge"><%=forum.getCatégorie().getNom()%></</span>
				</div>
				
				<div class="tt-col-value hide-mobile"><%=forum.getLikes()%></div>
				<div class="tt-col-value tt-color-select hide-mobile"><%=forum.getDislikes()%></div>
				<div class="tt-col-value hide-mobile">
					<%=forum.getCommentaires().size()%></div>
				<div class="tt-col-value hide-mobile">
					<%-- Utiliser SimpleDateFormat pour formater la date --%>

					<%=dateFormat.format(forum.getDatePublication())%></div>
			</div>
			<%
				} // Fin de la boucle for
			%>
		</div>
	</div>
	</main>
</body>
</html>