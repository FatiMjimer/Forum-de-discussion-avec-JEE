
<!DOCTYPE html>
<%@page import="model.Utilisateur"%>

<html>

<body>

	<header id="tt-header">
		<div class="container">
			<div class="row tt-row no-gutters">
				<div class="col-auto">
					<!-- toggle mobile menu -->
					<a class="toggle-mobile-menu" href="#"> <svg class="tt-icon">
                      <use xlink:href="#icon-menu_icon"></use>
                    </svg>
					</a>
					<!-- /toggle mobile menu -->
					<!-- logo -->
					<div class="tt-logo">
						<a href="index.jsp"><img src="images/logo.png" alt=""></a>
					</div>
					<!-- /logo -->
					<!-- desctop menu -->
					<div class="tt-desktop-menu">
						<nav>
							<ul>
								<li><a href="index.jsp"><span>Acceuil</span></a></li>
								<li><a href="page-categories.jsp"><span>Categorie</span></a></li>
								<li><a href="page-create-topic.jsp"><span>Publier</span></a></li>
								<li><a href="page-single-user.html"><span>Pages</span></a>
									<ul>
										<li><a href="page-about.jsp">A propos</a></li>
										<li><a href="page-tabs_guidelines.jsp">Guide</a></li>
										<li><a href="Contact.jsp">Contact</a></li>
									</ul></li>
							</ul>
						</nav>
					</div>


					<!-- /desctop menu -->
					<style>
.tt-search {
	width: 200px;
}

.tt-search__input {
	width: 100px;
	padding: 5px;
}

.tt-account-btn {
	margin-left: 30px;
}
</style>

					<!-- tt-search -->
					<div class="tt-search">
						<!-- toggle -->
						<button class="tt-search-toggle" data-toggle="modal"
							data-target="#modalAdvancedSearch">
							<svg class="tt-icon">
            <use xlink:href="#icon-search"></use>
        </svg>
						</button>
						<!-- /toggle -->
						<form class="search-wrapper" method="get"
							action="page-categories_single.jsp">
							<div class="search-form">
								<input type="text" class="tt-search__input"
									placeholder="Recherche" name="nom">
								<!-- Reduire le bouton de recherche -->
								<button class="tt-search__btn tt-search__btn--short"
									type="submit">
									<svg class="tt-icon">
                    <use xlink:href="#icon-search"></use>
                </svg>
								</button>
							</div>
							<!-- Reduire le bouton de fermeture -->
							<button class="tt-search__close">
								<svg class="tt-icon">
                <use xlink:href="#cancel"></use>
            </svg>
							</button>
						</form>
					</div>
					<!-- /tt-search -->



					<div class="col-auto ml-auto">
						<div class="tt-account-btn">
							<%
								// Vérifier si l'utilisateur est connecté
								Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");
								if (utilisateur != null) {
							%>
							<!-- Afficher le nom de l'utilisateur -->

							<a href="page-single-user.jsp"><span
								class="btn btn-secondary"> <%=utilisateur.getNomUtilisateur()%></span></a>
							<a href="deconnexion" class="btn btn-primary">Se deconnecter</a>
							<%
								} else {
							%>
							<!-- Afficher les boutons de connexion et d'inscription -->
							<a href="page-login.jsp" class="btn btn-primary">Se connecter</a>
							<a href="page-signup.jsp" class="btn btn-secondary">S'inscrire</a>
							<%
								}
							%>
						</div>
					</div>
</div>
				</div>
			</div>
	</header>
</body>
</html>
