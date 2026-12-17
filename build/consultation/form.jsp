<%@ page import="java.util.List , model.Medecin , model.Patient , model.EtablissementMedical" %>
<%
    List<Medecin> listeMed = (List<Medecin>)request.getAttribute("listeMed");
    List<Patient> listePat = (List<Patient>)request.getAttribute("listePat");
    List<EtablissementMedical> listeEtab = (List<EtablissementMedical>)request.getAttribute("listeEtab");
%>  
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="<%= request.getContextPath() %>/Consultation" method="post">
    <p>
    <label for="">Liste des medecins</label>
        <select name="listeMed" id="">
            <%
                if(listeMed != null){
                    for(int i=0; i<listeMed.size(); i++){ %>
                        <option value="<%= listeMed.get(i).getId() %>" > <%= listeMed.get(i).getNom() %></option>
                    <% }
                }
            %>
        </select>
    </p>
    <p><label for="">Liste des patients</label>
        <select name="listePat" id="">
            <%
                if(listePat != null){
                    for(int i=0; i<listePat.size(); i++){ %>
                        <option value="<%= listePat.get(i).getId() %>" > <%= listePat.get(i).getNom() %></option>
                    <% }
                }
            %>
        </select>
    </p>
    <p><label for="">Liste des etablissements</label>
        <select name="listeEtab" id="">
            <%
                if(listeEtab != null){
                    for(int i=0; i<listeEtab.size(); i++){ %> 
                        <option value="<%= listeEtab.get(i).getId() %>" > <%= listeEtab.get(i).getLibelle() %></option>
                    <% }
                }
            %>
        </select>
    </p>
    <p><label for="">Date de consultation</label>
        <input type="date" name="date_consultation" id="" required>
    </p>
    <p><label for="">Symptomes</label>
        <textarea name="symptomes" id="" rows="3" cols="50" required></textarea>
    </p>
    <p><label for="">Diagnostic</label>
        <textarea name="diagnostic" id="diagnostic" rows="3" cols="50" required></textarea>
    </p>
    <p><label for="">Poids</label>
        <input type="number" step="any" name="poids" id="" required>
    </p>
    <p><label for="">Tension arterielle : tension systolique</label>
        <input type="number" step="any" name="tension_systolique" id="" required>
    </p>
    <p><label for="">Tension arterielle : tension diastolique</label>
        <input type="number" step="any" name="tension_diastolique" id="" required>
    </p>
    <p><label for="">Temperature</label>
        <input type="number" step="any" name="temperature" id="" required>
    </p>
    <p><label for="">battement_coeur</label>
        <input type="number" step="any" name="battement_coeur" id="" required>
    </p>

        <button type="submit">Enregistrer</button>
    </form>
</body>
</html>