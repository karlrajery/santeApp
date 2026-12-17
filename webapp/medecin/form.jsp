<%@ page import="java.util.List, model.Specialite" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Nouveau medecin</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Nouveau medecin</h2>

    <p><a href="/santeapp/Medecin">&larr; Liste des medecins</a></p>

    <form action="/santeapp/Medecin" method="post">
        <label for="nom">Nom :</label><br>
        <input type="text" name="nom" id="nom" placeholder="Entrez le nom du medecin" required>
        <br><br>

        <label for="prenom">Prenom :</label><br>
        <input type="text" name="prenom" id="prenom" placeholder="Entrez le prenom du medecin" required>
        <br><br>

        <label for="genre">Genre :</label><br>
        <select name="genre" id="genre" required>
            <option value="F">Feminin</option>
            <option value="M">Masculin</option>
        </select>
        <br><br>

        <label for="dateNaissance">Date de naissance :</label><br>
        <input type="date" name="dateNaissance" id="dateNaissance" required>
        <br><br>

        <label for="lieuNaissance">Lieu de naissance :</label><br>
        <input type="text" name="lieuNaissance" id="lieuNaissance" placeholder="Lieu de naissance" required>
        <br><br>

        <fieldset>
            <legend>Specialites</legend>
            <%
                List<Specialite> listSpe = (List<Specialite>) request.getAttribute("listeSpe");
                if (listSpe == null || listSpe.isEmpty()) {
            %>
                Aucune specialite disponible.<br>
            <%
                } else {
                    for (Specialite s : listSpe) {
            %>
                <label>
                    <input type="checkbox" name="spe" value="<%= s.getId() %>">
                    <%= s.getLibelle() %>
                </label>
                <br>
            <%
                    }
                }
            %>
        </fieldset>
        <br>

        <input type="submit" id="enregistrer" value="Enregistrer">
        <input type="reset" value="Effacer">
    </form>
</body>
</html>