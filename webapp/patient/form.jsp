<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Nouveau patient</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Nouveau patient</h2>

    <form action="/santeapp/Patient" method="post">
        <p>Nom : <input type="text" name="nom" maxlength="50" required></p>
        <p>Prénom : <input type="text" name="prenom" maxlength="100" required></p>
        <p>Date de naissance : <input type="date" name="dateNaissance" required></p>
        <p>Lieu de naissance : <input type="text" name="lieuNaissance" maxlength="50" required></p>
        <p>Genre :
            <select name="genre" required>
                <option value="M">M</option>
                <option value="F">F</option>
            </select>
            
        </p>
        <p>Contact : <input type="number" name="contact"></p>
        <p>CIN : <input type="number" name="cin"></p>
        <p>Adresse : <input type="text" name="adresse" maxlength="50"></p>

        <button type="submit">Enregistrer</button>
        <a href="/santeapp/Patient">Annuler</a>
    </form>
    <script>
        document.querySelector("form").addEventListener("submit", async (e) => {
            e.preventDefault();
            const form = e.target;
            document.getElementById("erreur")?.remove();
            try {
                const response = await fetch(form.action, {
                    method: "POST",
                    body: new URLSearchParams(new FormData(form))
                });
                const data = await response.json();
                if (data.ok) {
                    location.href = "/santeapp/Patient";
                } else {
                    const p = document.createElement("p");
                    p.id = "erreur";
                    p.style.color = "red";
                    p.textContent = data.message;
                    form.append(p);
                }
            } catch (error) {
                alert("Oups ! " + error.message);
            }
        });
    </script>
</body>
</html>
