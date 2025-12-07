<%@page import="Dao.KeywordDao"%>
<%@page import="model.Keyword"%>
<%@page import="Dao.CatégorieDao"%>
<%@page import="model.Catégorie"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    CatégorieDao dao = new CatégorieDao();
    List<Catégorie> categorie = dao.getAllCategories();
    KeywordDao kdao = new KeywordDao();
    List<Keyword> keyword = kdao.getAllkeyword();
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
   <!-- tt-mobile menu -->
	<%@ include file="navbar.jsp" %>
    <main id="tt-pageContent">
    <div class="tt-custom-mobile-indent container">
        <div class="tt-categories-title">
            <div class="tt-title">Categories</div>
            <div class="tt-search">
                <form class="search-wrapper" method="get" action="searchCategories.jsp">
                    <div class="search-form">
                        <input type="text" class="tt-search__input"
                            placeholder="Catégories de recherche" name="nom">
                        <button class="tt-search__btn" type="submit">
                            <svg class="tt-icon">
                              <use xlink:href="#icon-search"></use>
                            </svg>
                        </button>
                        <button class="tt-search__close">
                            <svg class="tt-icon">
                              <use xlink:href="#icon-cancel"></use>
                            </svg>
                        </button>
                    </div>
                </form>
            </div>
        </div>
        <div class="tt-categories-list">
            <div class="row">
                <%
                for (Catégorie catégorie : categorie) {
                %>
                <div class="col-md-6 col-lg-4">
                    <div class="tt-item">
                        <div class="tt-item-header">
                            <ul class="tt-list-badge">
                             <a href="forum.jsp?categorieId=<%=catégorie.getId()%>">
                                <li><span class="tt-color01 tt-badge"><%=catégorie.getNom()%></span></li> </a>
                            </ul>
                        </div>
                        <div class="tt-item-layout">
                            <div class="innerwrapper">
                                <%=catégorie.getDescription()%>
                            </div>
                            <div class="innerwrapper">
                                <h6 class="tt-title">Tags similaires</h6>
                                <ul class="tt-list-badge">
                                    <%
                                    List<Keyword> keywords = catégorie.getKeyword();
                                    for (Keyword keywordd : keywords) {
                                    %>
                                    <li><span class="tt-badge"><%=keywordd.getNom()%></span></li>
                                    <%
                                    }
                                    %>
                                </ul>
                            </div>
                           
                        </div>
                    </div>
                </div>
                <%
                }
                %>
            </div>
        </div>
    </div>
	</main>
</body>
</html>