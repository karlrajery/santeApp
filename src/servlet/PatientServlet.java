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
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            PrintWriter out = response.getWriter();

            try {
                if ("D".equals(request.getParameter("action"))) {
                    int id = Integer.parseInt(request.getParameter("id"));
                    new Patient(id).remove();
                } else {
                    String nom = request.getParameter("nom");
                    String prenom = request.getParameter("prenom");
                    Date dateNaissance = new SimpleDateFormat("yyyy-MM-dd")
                            .parse(request.getParameter("dateNaissance"));
                    String lieu = request.getParameter("lieuNaissance");
                    String genre = request.getParameter("genre");
                    int contact = Integer.parseInt(request.getParameter("contact"));
                    long cin = Long.parseLong(request.getParameter("cin"));
                    String adresse = request.getParameter("adresse");
                    new Patient(nom, prenom, dateNaissance, lieu, genre, contact, cin, adresse).save();
                }
                out.print("{\"ok\":true}");
            } catch (Exception e) {
                response.setStatus(400);
                String msg = String.valueOf(e.getMessage()).replace("\\", "\\\\").replace("\"", "'");
                out.print("{\"ok\":false,\"message\":\"" + msg + "\"}");
            }
        }
    }