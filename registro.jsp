<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>IMC Monitor - Registro</title>
</head>
<body>
    <h1>Registro de Usuario</h1>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <p style="color: red;"><%= error %></p>
    <% } %>

    <form action="registro" method="POST">
        <p>Nombre Completo:</p>
        <input type="text" name="nombreCompleto" required>
        <br><br>

        <p>Nombre de Usuario:</p>
        <input type="text" name="username" required>
        <br><br>

        <p>Contrasena:</p>
        <input type="password" name="password" required>
        <br><br>

        <p>Edad (minimo 15 anios):</p>
        <input type="number" name="edad" min="15" required>
        <br><br>

        <p>Sexo:</p>
        <select name="sexo" required>
            <option value="">Selecciona...</option>
            <option value="M">Masculino</option>
            <option value="F">Femenino</option>
        </select>
        <br><br>

        <p>Estatura en metros (entre 1.00 y 2.50):</p>
        <input type="number" name="estatura" step="0.01" min="1.00" max="2.50" required>
        <br><br>

        <button type="submit">Registrarse</button>
    </form>

    <br>
    <p>Ya tienes cuenta? <a href="login.jsp">Inicia sesion</a></p>
</body>
</html>
