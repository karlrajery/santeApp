<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Patient" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical - Detail patient</title>
</head>
<body>
    <h1>ETU004720</h1>
    <h2>Detail patient</h2>

    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <%-- <th>Id</th> --%>
            <th>Nom</th>
            <th>Prenom</th>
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
                String contactTexte = "-";
                if (p.getContact() != null) {
                    contactTexte = String.valueOf(p.getContact());
                }
                String cinTexte = "-";
                if (p.getCin() != null) {
                    cinTexte = String.valueOf(p.getCin());
                }
        %>
        <tr>
            <%-- <td><%= p.getId() %></td> --%>
            <td><%= p.getNom() %></td>
            <td><%= p.getPrenom() %></td>
            <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy").format(p.getDatenaissance()) %></td>
            <td><%= p.getLieuNaissance() %></td>
            <td><%= p.getGenre() %></td>
            <td><%= contactTexte %></td>
            <td><%= cinTexte %></td>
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
    <div id="qr"></div>
    <div id="qrUrl"></div>

    <%
        int idPatient = 0;
        if (p != null) {
            idPatient = p.getId();
        }
    %>
    <script src="/santeapp/js/qrcode.js"></script>
    <script>
        const patientId = <%= idPatient %>;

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
                const c = consultations[i];
                let date = "";
                if (c.DateConsultation) {
                    date = c.DateConsultation.substring(8, 10) + "/" + c.DateConsultation.substring(5, 7) + "/" + c.DateConsultation.substring(0, 4);
                }
                let diagnostic = "";
                if (c.diagnostic) {
                    diagnostic = c.diagnostic;
                }
                const valeurs = [i + 1, date, c.medecin.nom + " " + c.medecin.prenom, diagnostic, c.etablissement.libelle];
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

        if (patientId > 0) {
            const urlPatient = window.location.origin + "/santeapp/Patient?id=" + patientId;
            const qr = qrcode(0, "M");
            qr.addData(urlPatient);
            qr.make();
            const qr1 = document.getElementById("qr").innerHTML = qr.createImgTag(6, 12, "QR code");
            document.getElementById("qrUrl").textContent = qr1;
        }
    </script>
</body>
</html>
