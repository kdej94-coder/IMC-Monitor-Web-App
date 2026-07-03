package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Usuario;
import model.Medicion;
import model.MedicionDAO;

/**
 * Servlet IMCServlet - Controlador para calcular el IMC.
 * Forma parte del CONTROLADOR en la arquitectura MVC.
 * Formula: IMC = peso / estatura^2
 */
public class IMCServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Verificar que el usuario tenga sesion activa
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        String pesoStr = request.getParameter("peso");

        try {
            double peso = Double.parseDouble(pesoStr);

            // Validar peso positivo
            if (peso <= 0) {
                request.setAttribute("error", "El peso debe ser mayor a 0.");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                return;
            }

            // Calcular IMC
            double estatura = usuario.getEstatura();
            double imc = peso / (estatura * estatura);
            imc = Math.round(imc * 100.0) / 100.0;

            // Determinar categoria
            String categoria;
            if (imc < 18.5) {
                categoria = "Bajo peso";
            } else if (imc < 25.0) {
                categoria = "Normal";
            } else if (imc < 30.0) {
                categoria = "Sobrepeso";
            } else {
                categoria = "Obesidad";
            }

            // Guardar en base de datos
            Medicion medicion = new Medicion(usuario.getId(), peso, imc, categoria);
            MedicionDAO dao = new MedicionDAO();
            dao.guardar(medicion);

            // Enviar resultado al dashboard
            request.setAttribute("imcActual", imc);
            request.setAttribute("categoriaActual", categoria);
            request.setAttribute("pesoActual", peso);
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Ingresa un valor numerico valido para el peso.");
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        }
    }
}
