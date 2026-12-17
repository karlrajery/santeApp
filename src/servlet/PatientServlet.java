    package servlet;

    import java.io.IOException;
    import java.io.PrintWriter;
    import java.text.SimpleDateFormat;
    import java.util.Date;
    import java.util.ArrayList;
    import java.util.List;

    import javax.servlet.ServletException;
    import javax.servlet.http.HttpServlet;
    import javax.servlet.http.HttpServletRequest;
    import javax.servlet.http.HttpServletResponse;

    import com.google.gson.Gson;
    import com.google.gson.GsonBuilder;

    import model.Patient;

    public class PatientServlet extends HttpServlet {


        protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            String action = request.getParameter("action");
            String idParam = request.getParameter("id");

            if ("F".equals(action)) {
                try {
                    Patient ps = new Patient(Integer.parseInt(idParam)).findById();
                    request.setAttribute("fichePatient", ps);
                    request.getRequestDispatcher("/patient/fiche.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendError(400, e.getMessage());
                }

            } else if (action == null && idParam != null) {
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                PrintWriter out = response.getWriter();
                try {
                    Patient ps = new Patient(Integer.parseInt(idParam)).findById();
                    if (ps == null) {
                        response.setStatus(404);
                        out.print("{\"ok\":false,\"message\":\"Patient introuvable\"}");
                        return;
                    }
                    Gson g = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
                    out.print(g.toJson(ps));
                } catch (Exception e) {
                    response.setStatus(400);
                    String msg = String.valueOf(e.getMessage()).replace("\\", "\\\\").replace("\"", "'");
                    out.print("{\"ok\":false,\"message\":\"" + msg + "\"}");
                }

            } else {
                List<Patient> patients = new ArrayList<>();
                try {
                    patients = Patient.findAll();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                request.setAttribute("listePatients", patients);
                request.getRequestDispatcher("/patient/list.jsp").forward(request, response);
            }
        }
            
        protected void doPost(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
            request.setCharacterEncoding("UTF-8");

            if ("D".equals(request.getParameter("action"))) {
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                try {
                    int id = Integer.parseInt(request.getParameter("id"));
                    new Patient(id).remove();
                    out.print("{\"ok\":true}");
                } catch (Exception e) {
                    response.setStatus(400);
                    String msg = String.valueOf(e.getMessage()).replace("\\", "\\\\").replace("\"", "'");
                    out.print("{\"ok\":false,\"message\":\"" + msg + "\"}");
                }
                return;
            }

            try {
                String nom = request.getParameter("nom");
                String prenom = request.getParameter("prenom");
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                format.setLenient(false);
                Date dateNaissance = format.parse(request.getParameter("dateNaissance"));
                String lieu = request.getParameter("lieuNaissance");
                String genre = request.getParameter("genre");
                String adresse = request.getParameter("adresse");

                String contactTexte = request.getParameter("contact");
                if (contactTexte == null) {
                    contactTexte = "";
                }
                contactTexte = contactTexte.replaceAll("\\s+", "");
                String cinTexte = request.getParameter("cin");
                if (cinTexte == null) {
                    cinTexte = "";
                }
                cinTexte = cinTexte.replaceAll("\\s+", "");
                if (!contactTexte.matches("\\d{0,18}")) {
                    throw new IllegalArgumentException("Le contact doit contenir uniquement des chiffres (18 maximum).");
                }
                if (!cinTexte.matches("\\d{0,18}")) {
                    throw new IllegalArgumentException("Le CIN doit contenir uniquement des chiffres (18 maximum).");
                }
                Long contact = null;
                if (!contactTexte.isEmpty()) {
                    contact = Long.valueOf(contactTexte);
                }
                Long cin = null;
                if (!cinTexte.isEmpty()) {
                    cin = Long.valueOf(cinTexte);
                }

                if (dateNaissance.after(new Date())) {
                    throw new IllegalArgumentException("La date de naissance est dans le futur.");
                }
                boolean majeur = java.time.Period.between(
                        new java.sql.Date(dateNaissance.getTime()).toLocalDate(),
                        java.time.LocalDate.now()).getYears() >= 18;
                if (majeur && (contact == null || cin == null)) {
                    throw new IllegalArgumentException(
                        "Le contact et le CIN sont obligatoires pour un patient majeur (18 ans ou plus).");
                }

                new Patient(nom, prenom, dateNaissance, lieu, genre, contact, cin, adresse).save();
                response.sendRedirect(request.getContextPath() + "/Patient");
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.toString();
                }
                request.setAttribute("erreur", message);
                request.getRequestDispatcher("/patient/form.jsp").forward(request, response);
            }
        }
    }