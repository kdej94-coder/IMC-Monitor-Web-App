package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Usuario;
import model.Medicion;
import model.MedicionDAO;

/**
 * Servlet HistorialRESTServlet - Servicio web REST que retorna el historial
 * de mediciones en formato JSON.
 * Forma parte del CONTROLADOR en la arquitectura MVC.
 * Endpoint: GET /api/historial
 */
public class HistorialRESTServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // Verificar sesion
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.setStatus(401);
            out.print("{\"error\": \"No autorizado. Inicie sesion.\"}");
            out.flush();
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");

        try {
            MedicionDAO dao = new MedicionDAO();
            List<Medicion> historial = dao.obtenerHistorial(usuario.getId());

            // Construir JSON manualmente
            StringBuilder json = new StringBuilder();
            json.append("[");
            for (int i = 0; i < historial.size(); i++) {
                Medicion m = historial.get(i);
                json.append("{");
                json.append("\"id\":").append(m.getId()).append(",");
                json.append("\"peso\":").append(m.getPeso()).append(",");
                json.append("\"imc\":").append(m.getImc()).append(",");
                json.append("\"categoria\":\"").append(m.getCategoria()).append("\",");
                json.append("\"fecha\":\"").append(m.getFecha()).append("\"");
                json.append("}");
                if (i < historial.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");

            out.print(json.toString());
        } catch (Exception e) {
            response.setStatus(500);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
        }
        out.flush();
    }
}
