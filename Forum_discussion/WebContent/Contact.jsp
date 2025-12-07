<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Forum - Contact</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
<link rel="stylesheet" href="css/style.css">
<style>
    .contact-card i {
        font-size: 40px; 
        margin-bottom: 10px; 
    }
    .contact-area h3 {
        margin-bottom: 20px; 
    }
    .contact-card-section {
        position: fixed;
        bottom: 0;
        left: 0;
        width: 100%;
        transform: translateY(-450%);
    }
    .contact-card-section .container {
        margin: 0 auto; 
        max-width: 900px; 
    }
    .contact-card ul {
        list-style-type: none; 
        padding: 0;
        text-align: center; 
    }
    .contact-card ul li {
        margin-bottom: 20px;
    }
    #map-container {
        margin-top: 130px; /* Espacement par rapport à la section précédente */
        width: 60%;
        margin-left: auto;
        margin-right: auto;
    }
    #map {
        height: 400px;
        width: 100%;
    }
</style>
</head>
<body>

<!-- Navbar -->
<%@ include file="navbar.jsp"%>

<main id="tt-pageContent">
    <!-- Votre contenu principal va ici -->
    <div class="container">
        <!-- Contact Cards -->
        <section class="contact-card-section">
            <div class="row">
                <div class="col-md-4 col-sm-6">
                    <div class="contact-card">
                        <ul>
                            <li>
                                <i class="fas fa-phone-alt"></i>
                                <br>
                                <a href="tel:+145664474574">
                                   +212 (0) 522 24 06 05/42
                                </a>
                            </li>                                 
                        </ul>
                    </div>
                </div>
                <div class="col-md-4 col-sm-6">
                    <div class="contact-card">
                        <ul>
                            <li>
                                <i class="fas fa-envelope"></i>
                                <br>
                                <a href="mailto:contact.international@iga.ac.ma">
                                    contact.international@iga.ac.ma
                                </a>
                            </li>
                        </ul>
                    </div>
                </div>
                <div class="col-md-4 col-sm-6">
                    <div class="contact-card">
                        <ul>
                            <li>
                                <i class="fas fa-map-marker-alt"></i>
                                <br>
                                Place de la gare Casa Voyageurs, Casablanca Maroc.
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
        </section>

        <!-- Google Maps -->
        <div id="map-container">
            <div id="map"></div>
        </div>
    </div>
</main>

<script src="https://maps.googleapis.com/maps/api/js?key=AIzaSyBmceaWVI5rlnYrC37AFKTeyWkgzAciJH8&callback=initMap" async defer></script>
<script>
    function initMap() {
        // Coordonnées de Casablanca, Maroc
        var casablanca = { lat: 33.5731104, lng: -7.5898434 };
        
        // Créer une carte centrée sur Casablanca
        var map = new google.maps.Map(document.getElementById('map'), {
            zoom: 15,
            center: casablanca
        });

        // Ajouter un marqueur pour indiquer l'emplacement
        var marker = new google.maps.Marker({
            position: casablanca,
            map: map,
            title: 'Place de la gare Casa Voyageurs, Casablanca Maroc.'
        });
    }
</script>

</body>
</html>
