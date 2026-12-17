package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.EtablissementMedical;
import model.FiltreConsultation;
import model.Medecin;
import model.Patient;
import model.Consultation;

public class ConsultationServlet extends HttpServlet{
    protected void doGet(HttpServletRequest request,HttpServletResponse response)
    throws ServletException , IOException {
        String action = request.getParameter("action");
        if("S".equals(action)){
            try {
                request.setAttribute("listeMed", Medecin.findAll());
                request.setAttribute("listePat", Patient.findAll());
                request.setAttribute("listeEtab", EtablissementMedical.findAll());
                request.getRequestDispatcher("/consultation/form.jsp").forward(request, response);
            } catch (Exception e) {
                throw new ServletException("Erreur findAll : " + e.getMessage(),e);
            }
        }
        else if("C".equals(action)){
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            PrintWriter out = response.getWriter();
            try {
                Patient pat = new Patient();
                int patientId = Integer.parseInt(request.getParameter("patientId"));
                pat.setId(patientId);

                Gson g = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                Consultation consultation = new Consultation();
                consultation.setPatient(pat.findById());
                consultation.findByPatient();
                
                out.print(g.toJson(consultation.getPatient().getConsultations()));
            } catch (Exception e) {
                response.setStatus(400);
                String msg = String.valueOf(e.getMessage()).replace("\\", "\\\\").replace("\"", "'");
                out.print("{\"ok\":false,\"message\":\"" + msg + "\"}");
            }
        }
        else if("F".equals(action)){
            try {
            Medecin med = new Medecin();
            if(request.getParameter("medecin") != null && !request.getParameter("medecin").isEmpty()){
                med.setId(Integer.parseInt(request.getParameter("medecin")));
                med.findById();
            }
            Patient pat = new Patient();
            if(request.getParameter("patient") != null && !request.getParameter("patient").isEmpty()){
                pat.setId(Integer.parseInt(request.getParameter("patient")));
                pat.findById();
            }
            EtablissementMedical etab = new EtablissementMedical();
            if(request.getParameter("etab") != null && !request.getParameter("etab").isEmpty()){
                etab.setId(Integer.parseInt(request.getParameter("etab")));
                etab.findById();
            }   

            FiltreConsultation f = new FiltreConsultation(pat, med, etab);

            request.setAttribute("listeMed", Medecin.findAll());
            request.setAttribute("listePat", Patient.findAll());
            request.setAttribute("listeEtab", EtablissementMedical.findAll());
            request.setAttribute("listeConsu", Consultation.findAllWithFiltre(f));
            request.getRequestDispatcher("/consultation/list.jsp").forward(request, response);
            } catch (Exception e) {
                throw new ServletException("Erreur findWithFiltreConsultation : " + e.getMessage(),e);
            }
        }
        else if("D".equals(action)){
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                Consultation c = new Consultation();
                c.setId(id);
                request.setAttribute("consu", c.findById());
                request.getRequestDispatcher("/consultation/fiche.jsp").forward(request, response);
            } catch (Exception e) {
                throw new ServletException("Erreur findById : " + e.getMessage(),e);
            }
        }
        else{
            try {
                request.setAttribute("listeMed", Medecin.findAll());
                request.setAttribute("listePat", Patient.findAll());
                request.setAttribute("listeEtab", EtablissementMedical.findAll());
                request.setAttribute("listeConsu", Consultation.findAll());
                request.getRequestDispatcher("/consultation/list.jsp").forward(request, response);
            } catch (Exception e) {
                throw new ServletException("Erreur findAll : " + e.getMessage(),e);
            }
        }
    }

    protected void doPost(HttpServletRequest request,HttpServletResponse response)
    throws ServletException , IOException{
        request.setCharacterEncoding("UTF-8");
        try{
            Medecin med = new Medecin();
            med.setId(Integer.parseInt(request.getParameter("listeMed")));
            med.findById();

            Patient pat = new Patient();
            pat.setId(Integer.parseInt(request.getParameter("listePat")));
            pat.findById();

            EtablissementMedical etab = new EtablissementMedical();
            etab.setId(Integer.parseInt(request.getParameter("listeEtab")));
            etab.findById();

            Consultation consultation = new Consultation();
            consultation.setMedecin(med);
            consultation.setPatient(pat);
            consultation.setEtablissement(etab);
            consultation.setDateConsultation(java.sql.Date.valueOf(request.getParameter("date_consultation")));
            consultation.setSymptomes(request.getParameter("symptomes"));
            consultation.setDiagnostic(request.getParameter("diagnostic"));
            consultation.setPoids(Double.parseDouble(request.getParameter("poids")));
            consultation.setTensionSystolique(Integer.parseInt(request.getParameter("tension_systolique")));
            consultation.setTensionDiastolique(Integer.parseInt(request.getParameter("tension_diastolique")));
            consultation.setTemperatures(Double.parseDouble(request.getParameter("temperature")));
            consultation.setBattementCoeur(Integer.parseInt(request.getParameter("battement_coeur")));

            consultation.save();
            response.sendRedirect(request.getContextPath() + "/Consultation");
        }
        catch(Exception e){
            throw new ServletException("Erreur save : " + e.getMessage(), e);
        }
    }
}