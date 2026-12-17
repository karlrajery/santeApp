<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Patient" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Détail patient</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Détail patient</h2>
    <p><a href="/santeapp/Patient">Retour</a></p>

    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <%-- <th>Id</th> --%>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Date de naissance</th>
            <th>Lieu de naissance</th>
            <th>Genre</th>
            <th>Contact</th>
            <th>CIN</th>
            <th>Adresse</th>
        </tr>
        <%
            Patient p = (Patient) request.getAttribute("fichePatient");
            if (p != null) {
        %>
        <tr>
            <%-- <td><%= p.getId() %></td> --%>
            <td><%= p.getNom() %></td>
            <td><%= p.getPrenom() %></td>
            <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy").format(p.getDatenaissance()) %></td>
            <td><%= p.getLieuNaissance() %></td>
            <td><%= p.getGenre() %></td>
            <td><%= p.getContact() %></td>
            <td><%= p.getCin() %></td>
            <td><%= p.getAdresse() %></td>
        </tr>
        <%
            }
        %>
    </table>
</body>
</html>
