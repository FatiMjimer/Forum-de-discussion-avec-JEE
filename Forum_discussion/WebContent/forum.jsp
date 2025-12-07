<%@page import="Dao.ForumDao"%>
<%@page import="Dao.KeywordDao"%>
<%@page import="Dao.CatégorieDao"%>
<%@page import="model.Forum"%>
<%@page import="model.Keyword"%>
<%@page import="model.Catégorie"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
    String idParam = request.getParameter("id");
    int categorieId = 0; // Valeur par défaut
    if (idParam != null && !idParam.isEmpty()) {
        try {
            categorieId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            // Gérer l'erreur de conversion
            e.printStackTrace();
        }
    }
    CatégorieDao categorieDao = new CatégorieDao();
    Catégorie categorie = categorieDao.getCategorieById(categorieId);
    ForumDao forumDao = new ForumDao();
    List<Forum> forums = forumDao.getForumsByCategorieId(categorieId);

    KeywordDao kdao = new KeywordDao();
    List<Keyword> keyword = kdao.getAllkeyword();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>Forum discussion</title>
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
    <!-- tt-mobile menu -->
    <%@ include file="navbar.jsp"%>

    <main id="tt-pageContent" class="tt-offset-small">
        <div class="container">
            <div class="tt-topic-list">
                <div class="tt-list-header">
                    <div class="tt-col-topic">Sujet</div>
                    <div class="tt-col-category">Catégorie</div>
                    <div class="tt-col-value hide-mobile">J'aime</div>
                    <div class="tt-col-value hide-mobile">N'aime pas</div>
                    <div class="tt-col-value hide-mobile">Réponses</div>
                    <div class="tt-col-value">Date de publication</div>
                </div>

                <%
                for (Forum forum : forums) {
                    List<Keyword> keywords = forum.getKeywords();
                %>

                <div class="tt-item tt-itemselect">
                    <div class="tt-col-avatar">
                        <svg class="tt-icon">
                            <use xlink:href="#icon-ava-f"></use>
                        </svg>
                    </div>
                    <div class="tt-col-description">
                        <h6 class="tt-title">
                            <a href="page-single-topic.jsp?id=<%=forum.getId()%>">
                                <svg class="tt-icon">
                                    <use xlink:href="#icon-pinned"></use>
                                </svg>
                                <%=forum.getTitre()%>
                            </a>
                        </h6>
                        <div class="row align-items-center no-gutters">
                            <div class="col-11">
                                <ul class="tt-list-badge">
                                    <%
                                    for (Keyword keywordd : keywords) {
                                    %>
                                    <li><a href="#"><span class="tt-badge"><%=keywordd.getNom()%></span></a></li>
                                    <%
                                    }
                                    %>
                                </ul>
                            </div>
                            <div class="col-1 ml-auto show-mobile">
                                <div class="tt-value">1h</div>
                            </div>
                        </div>
                    </div>
                    <div class="tt-col-category">
                        <span class="tt-color01 tt-badge"><%=forum.getCatégorie().getNom()%></span>
                    </div>
                    <div class="tt-col-value hide-mobile"><%=forum.getLikes()%></div>
                    <div class="tt-col-value tt-color-select hide-mobile"><%=forum.getDislikes()%></div>
                    <div class="tt-col-value hide-mobile"><%=forum.getCommentaires().size()%></div>
                    <div class="tt-col-value hide-mobile">
                        <%
                        java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd/MM/yy HH:mm");
                        %>
                        <%=dateFormat.format(forum.getDatePublication())%>
                    </div>
                </div>
                <%
                }
                %>
            </div>
        </div>
    </main>
</body>
</html>
