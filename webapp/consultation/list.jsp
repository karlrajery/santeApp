<%@ page import="java.util.List , java.util.Arrays , java.util.ArrayList, model.*  " %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Liste des consultations</h2>
    <p><a href="/santeapp/Consultation?action=S">+ Nouveau consultation</a></p>
    <form action="/santeapp/Consultation" method="get">
        <input type="hidden" name="action" value="F">
        <%-- <label for="nom">Nom :</label>
        <input type="text" name="nom" id="nom" value="<%= request.getParameter("nom") != null ? request.getParameter("nom") : "" %>">
        <br> --%>
        <label for="spemed">Medecin :</label>
        <select name="medecin" id="medecin">
            <option value="">-- Null --</option>
            <%
                List<Medecin> listMed = (List<Medecin>) request.getAttribute("listeMed");             
                for (Medecin d : listMed) {
            %>
                <option value="<%= d.getId() %>"><%= d.getNom() %></option>
            <% } %>
        </select>
        <label for="spepat">Patient :</label>
        <select name="patient" id="patient">
            <option value="">-- Null --</option>
            <%
                List<Patient> listPat = (List<Patient>) request.getAttribute("listePat");             
                for (Patient p : listPat) {
            %>
                <option value="<%= p.getId() %>"><%= p.getNom() %></option>
            <% } %>
        </select>
        <br>
        <label for="speetab">Etablissement :</label>
        <select name="etab" id="etab">
            <option value="">-- Null --</option>
            <%
                List<EtablissementMedical> listEtab = (List<EtablissementMedical>) request.getAttribute("listeEtab");             
                for (EtablissementMedical etab : listEtab) {
            %>
                <option value="<%= etab.getId() %>"><%= etab.getLibelle() %></option>
            <% } %>
        </select>
        <br>
        <br>
        <input type="submit" value="Filtrer">
    </form>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>Patient</th>
            <th>Medecin</th>
            <th>Date consultation</th>
            <th>Etablissement medical</th>
            <th>Action</th>
        </tr>
        <%
            List<Consultation> liste = (List<Consultation>) request.getAttribute("listeConsu");
            if (liste != null) {
                for (Consultation c : liste) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getPatient().getNom() %> <%= c.getPatient().getPrenom() %></td>
            <td><%= c.getMedecin().getNom() %> <%= c.getMedecin().getPrenom() %></td>
            <td><%= c.getDateConsultation() %></td>
            <td><%= c.getEtablissement().getLibelle() %></td>
            <td><a href="/santeapp/Consultation?id=<%= c.getId() %>&action=D">Voir fiche</a></td>
        </tr>
        <%
                }
            }
        %>
</table>
</body>
</html>