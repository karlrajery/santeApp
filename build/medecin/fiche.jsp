<%@ page import="java.util.List , java.util.Arrays , java.util.ArrayList, model.Medecin , model.Specialite ,model.Medecin  " %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>ETU004720</h1>
    <p><a href="/santeapp/Medecin?action=S">+ Nouveau medecint</a></p>
    <p><a href="/santeapp/Medecin">Liste des medecin</a></p>
    <%-- <form action="/santeapp/Medecin" method="get">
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
    </form> --%>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Id</th>
            <th>Nom</th>
            <th>Prenom</th>
            <th>Genre</th>
            <th>Date de naissance</th>
            <th>Lieu de naissance</th>
            <th>Specialites</th>
        </tr>
        <%
            Medecin m = (Medecin) request.getAttribute("med");
            if (m != null) {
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
                    <%= m.getLibelle() %><br>
                <%
                        }
                    }
                %>
            </td>
        </tr>
        <%
            }
        %>
</table>

    <div>
        <button type="button" onclick="window.location.href='/santeapp/Medecin'">Retour</button>
        <button type="button" id="btnConsu">Voir les consultations</button>
    </div>
    <div id="consu"></div>


        <%
        int idMed = 0;
        if (m != null) {
            idMed = m.getId();
        }
    %>

<script>
        const MedId = <%= idMed %>;

        async function fetchConsultations() {
            const zone = document.getElementById("consu");
            try {
                const response = await fetch("/santeapp/Medecin?action=M&MedecinId=" + MedId);
                const data = await response.json();
                if (!response.ok) throw new Error(data.message);
                afficherConsultation(data);
            } catch (error) {
                zone.style.color = "red";
                zone.textContent = "Oups ! " + error.message;
            }
        }

        function afficherConsultation(consultations) {
            const zone = document.getElementById("consu");
            zone.style.color = "black";
            zone.textContent = "";
            if (consultations.length === 0) {
                zone.textContent = "Aucune consultation.";
                return;
            }
            const table = document.createElement("table");
            table.border = 1;
            table.cellPadding = 5;
            const entete = document.createElement("tr");
            const titres = ["No", "Date", "Medecin", "Diagnostic", "Etablissement"];
            for (let j = 0; j < titres.length; j++) {
                const th = document.createElement("th");
                th.textContent = titres[j];
                entete.appendChild(th);
            }
            table.appendChild(entete);
            for (let i = 0; i < consultations.length; i++) {
                const m = consultations[i];
                let date = "";
                if (m.DateConsultation) {
                    date = m.DateConsultation.substring(8, 10) + "/" + m.DateConsultation.substring(5, 7) + "/" + m.DateConsultation.substring(0, 4);
                }
                let diagnostic = "";
                if (m.diagnostic) {
                    diagnostic = m.diagnostic;
                }
                const valeurs = [i + 1, date, m.Medecin.nom + " " + m.Medecin.prenom, diagnostic, m.etablissement.libelle];
                const tr = document.createElement("tr");
                for (let j = 0; j < valeurs.length; j++) {
                    const td = document.createElement("td");
                    td.textContent = valeurs[j];
                    tr.appendChild(td);
                }
                table.appendChild(tr);
            }
            zone.appendChild(table);
        }

        document.getElementById("btnConsu").addEventListener("click", fetchConsultations);
    </script>
</body>
</html>