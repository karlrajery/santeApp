<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Patient" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Liste des patients</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Liste des patients</h2>
    <p><a href="/santeapp/patient/form.jsp">+ Nouveau patient</a></p>

    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>Nom</th>
            <th>Prenom</th>
            <%-- <th>Date de naissance</th> --%>
            <%-- <th>Lieu de naissance</th> --%>
            <%-- <th>Genre</th> --%>
            <%-- <th>Contact</th> --%>
            <%-- <th>CIN</th> --%>
            <%-- <th>Adresse</th> --%>
            <th>Action</th>
            <th>Fiche</th>
        </tr>
        <%
            List<Patient> liste = (List<Patient>) request.getAttribute("listePatients");
            if (liste != null) {
                int i = 1;
                for (Patient p : liste) {
        %>
        <tr>
            <td><%= i++ %></td>
            <td><%= p.getNom() %></td>
            <td><%= p.getPrenom() %></td>
            <%-- <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy").format(p.getDatenaissance()) %></td> --%>
            <%-- <td><%= p.getLieuNaissance() %></td> --%>
            <%-- <td><%= p.getGenre() %></td> --%>
            <%-- <td><%= p.getContact() %></td> --%>
            <%-- <td><%= p.getCin() %></td> --%>
            <%-- <td><%= p.getAdresse() %></td> --%>
            <td>
                <form id="myForm" class="form-suppr">
                    <input type="hidden" name="action" value="D">
                    <input type="hidden" name="id" value="<%= p.getId() %>">
                    <button type="submit">Supprimer</button>
                </form>
            </td>
            <td><a href="/santeapp/Patient?id=<%= p.getId() %>&action=F">Voir fiche</a></td>
        </tr>
        <%
                }
            }
        %>

    </table>
    <script>
        async function sendData(form) {
            form.querySelector(".erreur")?.remove();
            try {
                const response = await fetch("/santeapp/Patient", {
                    method: "POST",
                    body: new URLSearchParams(new FormData(form))
                });
                const data = await response.json();

                if (data.ok) {
                    window.location.href = "/santeapp/Patient";
                } else {
                    afficherErreur(form, data.message);
                }
            } catch (error) {
                afficherErreur(form, "Oups ! Quelque chose s'est mal passe : " + error.message);
            }
        }

        function afficherErreur(form, message) {
            const p = document.createElement("p");
            p.className = "erreur";
            p.style.color = "red";
            p.textContent = message;
            form.append(p);
        }

        document.addEventListener("DOMContentLoaded", () => {
            document.querySelectorAll(".form-suppr").forEach(form => {
                form.addEventListener("submit", (event) => {
                    event.preventDefault();
                    if (confirm("Supprimer ce patient ?")) sendData(form);
                });
            });
        });
    </script>
</body>
</html>


