package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.ArrayList;
import java.util.List;

import model.Specialite;
import model.Medecin;
import model.FiltreMedecin;

public class MedecinServlet extends HttpServlet{
    protected void doGet(HttpServletRequest request , HttpServletResponse response)
    throws ServletException , IOException{
        String action = request.getParameter("action");
            if("S".equals(action)){
                try {
                    request.setAttribute("listeSpe", Specialite.findAll());
                    request.getRequestDispatcher("/medecin/form.jsp").forward(request, response);
                } catch (Exception e) {
                    throw new ServletException("Erreur findAll : " + e.getMessage());
                }
            }
            else if("F".equals(action)){
                try {
                    String nom = request.getParameter("nom");
                    String[] specialites = request.getParameterValues("spe");
                    List<Integer> spe = new ArrayList<>();
                    if(specialites != null){
                        for(String s : specialites){
                            spe.add(Integer.parseInt(s));
                        }
                    }
                    request.setAttribute("listeSpe", Specialite.findAll());
                    request.setAttribute("listeMed", Medecin.findWithFilter(new FiltreMedecin(nom,spe)));
                    request.getRequestDispatcher("/medecin/list.jsp").forward(request, response);
                } catch (Exception e) {
                    throw new ServletException("Erreur findWithFiltre : " + e.getMessage());
                }
            }
            else{
                try {
                    request.setAttribute("listeSpe", Specialite.findAll());
                    request.setAttribute("listeMed", Medecin.findAll());
                    request.getRequestDispatcher("/medecin/list.jsp").forward(request, response);
                    
                } catch (Exception e) {
                    throw new ServletException("Erreur findAll : " + e.getMessage());
                }
            }
    }

    protected void doPost(HttpServletRequest request , HttpServletResponse response)
    throws ServletException , IOException{
        request.setCharacterEncoding("UTF-8");
        try {
            String[] specialites = request.getParameterValues("spe");
            int[] spe;
            List<Specialite> listeSpe = new ArrayList<Specialite>();
            if(specialites == null){
                spe = new int[0];
            }else{
                spe = new int[specialites.length];  
                for(int i=0; i<specialites.length; i++){
                    spe[i] = Integer.parseInt(specialites[i]);
                    listeSpe.add(new Specialite(spe[i]));
                }
            }
            Medecin med = new Medecin();
            med.setNom(request.getParameter("nom"));
            med.setPrenom(request.getParameter("prenom"));
            med.setGenre(request.getParameter("genre"));
            med.setDateNaissance(java.sql.Date.valueOf(request.getParameter("dateNaissance")));
            med.setLieuNaissance(request.getParameter("lieuNaissance"));
            med.setSpe(listeSpe);
            med.save();
        response.sendRedirect("/santeapp/Medecin?action=F");
        } catch (Exception e) {
            throw new ServletException("Erreur save : " + e.getMessage(),e);
        }
    }
}
