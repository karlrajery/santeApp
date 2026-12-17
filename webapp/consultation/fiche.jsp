<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.*" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Fiche consultation</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Fiche de la consultation</h2>
    <p><a href="/santeapp/Consultation">Retour à la liste</a></p>
    <%
        Consultation c = (Consultation) request.getAttribute("consu");
        if (c != null && c.getPatient() != null) {
    %>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>Patient</th>
            <th>Medecin</th>
            <th>Date consultation</th>
            <th>Etablissement medical</th>
            <th>Poids</th>
            <th>Tension systolique</th>
            <th>Tension diastolique</th>
            <th>Symptomes</th>
            <th>Diagnostic</th>
            <th>Battement coeur</th>
            <th>Temperature</th>
        </tr>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %></td>
            <td><%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %></td>
            <td><%= c.getDateConsultation() %></td>
            <td><%= c.getEtablissement().getLibelle() %></td>
            <td><%= c.getPoids() %></td>
            <td><%= c.getTensionSystolique() %></td>
            <td><%= c.getTensionDiastolique() %></td>
            <td><%= c.getSymptomes() %></td>
            <td><%= c.getDiagnostic() %></td>
            <td><%= c.getBattementCoeur() %></td>
            <td><%= c.getTemperatures() %></td>
        </tr>
    </table>
    <% } else { %>
        <p>Consultation introuvable.</p>
    <% } %>
</body>
</html>
