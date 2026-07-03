<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Usuario" %>
<%
    // Verificar sesion activa
    Usuario usuario = null;
    if (session != null) {
        usuario = (Usuario) session.getAttribute("usuario");
    }
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // Obtener resultados del calculo si existen
    Double imcActual = (Double) request.getAttribute("imcActual");
    String categoriaActual = (String) request.getAttribute("categoriaActual");
    Double pesoActual = (Double) request.getAttribute("pesoActual");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>IMC Monitor - Dashboard</title>
</head>
<body>
    <h1>IMC Monitor</h1>
    <p>Bienvenido, <strong><%= usuario.getNombreCompleto() %></strong> |
       Estatura: <strong><%= usuario.getEstatura() %>m</strong> |
       <a href="logout">Cerrar Sesion</a>
    </p>
    <hr>

    <% if (error != null) { %>
        <p style="color: red;"><%= error %></p>
    <% } %>

    <%-- Resultado del calculo actual --%>
    <% if (imcActual != null) { %>
        <div style="border: 1px solid #ccc; padding: 15px; margin-bottom: 20px; max-width: 400px; background-color: #f0f0f0;">
            <h3>Resultado del Calculo</h3>
            <p>Peso: <strong><%= String.format("%.2f", pesoActual) %> kg</strong></p>
            <p>IMC: <strong><%= String.format("%.2f", imcActual) %></strong></p>
            <p>Categoria: <strong><%= categoriaActual %></strong></p>
        </div>
    <% } %>

    <%-- Formulario para calcular IMC --%>
    <h2>Calcular IMC</h2>
    <form action="calcular" method="POST">
        <p>Ingresa tu peso en kilogramos:</p>
        <input type="number" name="peso" step="0.01" min="0.01" required>
        <button type="submit">Calcular</button>
    </form>
    <hr>

    <%-- Tabla de historial (consumida via REST) --%>
    <h2>Historial de Mediciones</h2>
    <table border="1" cellpadding="8" cellspacing="0" id="tablaHistorial">
        <thead>
            <tr>
                <th>Fecha</th>
                <th>Peso (kg)</th>
                <th>IMC</th>
                <th>Categoria</th>
            </tr>
        </thead>
        <tbody id="bodyHistorial">
            <tr><td colspan="4">Cargando historial...</td></tr>
        </tbody>
    </table>

    <script>
        // Consumir el servicio REST para obtener el historial
        fetch('api/historial')
            .then(response => response.json())
            .then(data => {
                const tbody = document.getElementById('bodyHistorial');
                if (data.length === 0) {
                    tbody.innerHTML = '<tr><td colspan="4">No hay mediciones registradas.</td></tr>';
                    return;
                }
                let html = '';
                data.forEach(m => {
                    html += '<tr>';
                    html += '<td>' + m.fecha + '</td>';
                    html += '<td>' + m.peso.toFixed(2) + '</td>';
                    html += '<td>' + m.imc.toFixed(2) + '</td>';
                    html += '<td>' + m.categoria + '</td>';
                    html += '</tr>';
                });
                tbody.innerHTML = html;
            })
            .catch(err => {
                document.getElementById('bodyHistorial').innerHTML =
                    '<tr><td colspan="4" style="color:red;">Error al cargar historial.</td></tr>';
            });
    </script>

    <br>
    <p><strong>Referencia IMC (OMS):</strong> Bajo peso (&lt;18.5) | Normal (18.5-24.9) | Sobrepeso (25-29.9) | Obesidad (&ge;30)</p>
</body>
</html>
