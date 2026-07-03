<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>IMC Monitor - Iniciar Sesion</title>
</head>
<body>
    <h1>IMC Monitor - Iniciar Sesion</h1>

    <% String error = (String) request.getAttribute("error"); %>
    <% String exito = (String) request.getAttribute("exito"); %>

    <% if (error != null) { %>
        <p style="color: red;"><%= error %></p>
    <% } %>
    <% if (exito != null) { %>
        <p style="color: green;"><%= exito %></p>
    <% } %>

    <form action="login" method="POST">
        <p>Usuario:</p>
        <input type="text" name="username" required>
        <br><br>

        <p>Contrasena:</p>
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">Iniciar Sesion</button>
    </form>

    <br>
    <p>No tienes cuenta? <a href="registro.jsp">Registrate aqui</a></p>
</body>
</html>
