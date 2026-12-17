<%@ page import="java.util.List , java.util.Arrays , java.util.ArrayList, model.Medecin , model.Specialite   " %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Liste des medecins</h2>
    <p><a href="/santeapp/Medecin?action=S">+ Nouveau medecin</a></p>
    <form action="/santeapp/Medecin" method="get">
        <input type="hidden" name="action" value="F">
        <label for="nom">Nom :</label>
        <input type="text" name="nom" id="nom" value="<%= request.getParameter("nom") != null ? request.getParameter("nom") : "" %>">
        <br>
        <span>Specialites :</span>
            <%
                List<Specialite> listSpe = (List<Specialite>) request.getAttribute("listeSpe");
                List<String> sel = request.getParameterValues("spe") != null
                    ? Arrays.asList(request.getParameterValues("spe")) : new ArrayList<String>();
                for (Specialite s : listSpe) {
            %>
            <label for="">
                <input type="checkbox" name="spe" value="<%= s.getId() %>" <%= sel.contains(String.valueOf(s.getId())) ? "checked" :  "" %>><%= s.getLibelle()%>
            </label>
            <% } %>
        <br>
        <input type="submit" value="Filtrer">
    </form>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>Nom</th>
            <th>Prenom</th>
            <th>Genre</th>
            <th>Date de naissance</th>
            <th>Lieu de naissance</th>
            <th>Specialites</th>
            <th>Action</th>
        </tr>
        <%
            List<Medecin> liste = (List<Medecin>) request.getAttribute("listeMed");
            if (liste != null) {
                for (Medecin m : liste) {
        %>
        <tr>
            <td><%= m.getId() %></td>
            <td><%= m.getNom() %></td>
            <td><%= m.getPrenom() %></td>
            <td><%= m.getGenre() %></td>
            <td><%= m.getDateNaissance() %></td>
            <td><%= m.getLieuNaissance() %></td>
            <td>
                <%
                    if (m.getSpe() != null) {
                        for (Specialite s : m.getSpe()) {
                %>
                    <%= s.getLibelle() %><br>
                <%
                        }
                    }
                %>
            </td>
            <td><a href="/santeapp/Medecin?id=<%= m.getId() %>&action=D">Voir fiche</a></td>
        </tr>
        <%
                }
            }
        %>
</table>
</body>
</html>