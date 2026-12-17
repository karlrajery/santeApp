<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String erreur = (String) request.getAttribute("erreur");
    if (erreur != null) {
        erreur = erreur.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Nouveau patient</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Nouveau patient</h2>

    <% if (erreur != null) { %>
        <p style="color:red"><%= erreur %></p>
    <% } %>

    <form action="/santeapp/Patient" method="post">
        <p>Nom : <input type="text" name="nom" maxlength="50" required></p>
        <p>Prenom : <input type="text" name="prenom" maxlength="100" required></p>
        <p>Date de naissance : <input type="date" name="dateNaissance" required></p>
        <p>Lieu de naissance : <input type="text" name="lieuNaissance" maxlength="50" required></p>
        <p>Genre :
            <select name="genre" required>
                <option value="M">M</option>
                <option value="F">F</option>
            </select>
        </p>
        <p>Contact : <input type="number" name="contact"> (facultatif pour un mineur)</p>
        <p>CIN : <input type="number" name="cin"> (facultatif pour un mineur)</p>
        <p>Adresse : <input type="text" name="adresse" maxlength="50"></p>

        <button type="submit">Enregistrer</button>
        <a href="/santeapp/Patient">Annuler</a>
    </form>
</body>
</html>