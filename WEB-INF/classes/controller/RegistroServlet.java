package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Usuario;
import model.UsuarioDAO;

/**
 * Servlet RegistroServlet - Controlador para registrar nuevos usuarios.
 * Forma parte del CONTROLADOR en la arquitectura MVC.
 * Validaciones: estatura entre 1.00 y 2.50m, edad >= 15.
 */
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombreCompleto = request.getParameter("nombreCompleto");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String edadStr = request.getParameter("edad");
        String sexo = request.getParameter("sexo");
        String estaturaStr = request.getParameter("estatura");

        try {
            int edad = Integer.parseInt(edadStr);
            double estatura = Double.parseDouble(estaturaStr);

            // Validaciones del lado del servidor
            if (edad < 15) {
                request.setAttribute("error", "La edad debe ser de al menos 15 anios.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
                return;
            }

            if (estatura < 1.0 || estatura > 2.5) {
                request.setAttribute("error", "La estatura debe estar entre 1.00m y 2.50m.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
                return;
            }

            UsuarioDAO dao = new UsuarioDAO();

            if (dao.existeUsername(username)) {
                request.setAttribute("error", "El nombre de usuario ya existe. Elige otro.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
                return;
            }

            Usuario usuario = new Usuario(nombreCompleto, username, password, edad, sexo, estatura);
            boolean registrado = dao.registrar(usuario);

            if (registrado) {
                request.setAttribute("exito", "Registro exitoso. Ahora puedes iniciar sesion.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Error al registrar. Intenta de nuevo.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Datos numericos invalidos.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }
}
