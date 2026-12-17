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

    <div>
        <button type="button" onclick="window.location.href='/santeapp/Patient'">Retour</button>
        <button type="button" id="btnConsu">Voir les consultations</button>
    </div>
    <div id="consu"></div>

    <script>
        const patientId = <%= p != null ? p.getId() : 0 %>;

        async function fetchConsultations() {
            const zone = document.getElementById("consu");
            try {
                const response = await fetch("/santeapp/Consultation?action=C&patientId=" + patientId);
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
            zone.replaceChildren();
            if (consultations.length === 0) {
                zone.textContent = "Aucune consultation.";
                return;
            }
            const table = document.createElement("table");
            table.border = 1;
            table.cellPadding = 5;
            const entete = table.insertRow();
            ["N°", "Date", "Médecin", "Diagnostic", "Établissement"].forEach(titre => {
                const th = document.createElement("th");
                th.textContent = titre;
                entete.appendChild(th);
            });
            consultations.forEach((c, i) => {
                const tr = table.insertRow();
                [
                    i + 1,
                    c.medecin.id,
                    c.etablissement.id
                    c.DateConsultation ? c.DateConsultation.split("-").reverse().join("/") : "",
                    c.diagnostic ?? "",
                ].forEach(valeur => { tr.insertCell().textContent = valeur; });
            });
            zone.appendChild(table);
        }

        document.getElementById("btnConsu").addEventListener("click", fetchConsultations);
    </script>
</body>
</html>
