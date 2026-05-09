<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="co.edu.sena.evidenciaweb.model.Cliente" %>
<%
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
    String mensaje = request.getParameter("mensaje");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Clientes</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/styles.css">
</head>
<body>
<header>
    <h1>Gestión de clientes</h1>
    <p>Listado y operaciones CRUD del módulo web.</p>
</header>
<main>
    <section class="card">
        <% if (mensaje != null && !mensaje.isBlank()) { %>
            <div class="message"><%= mensaje %></div>
        <% } %>
        <% if (error != null && !error.isBlank()) { %>
            <div class="error"><%= error %></div>
        <% } %>
        <div class="actions">
            <a href="<%= request.getContextPath() %>/clientes?accion=nuevo">Registrar cliente</a>
            <a class="secondary" href="<%= request.getContextPath() %>/clientes">Listar todos</a>
            <a class="secondary" href="<%= request.getContextPath() %>/">Volver al inicio</a>
        </div>
        <form class="search-form" action="<%= request.getContextPath() %>/clientes" method="get">
            <input type="hidden" name="accion" value="buscar">
            <div>
                <label for="id">Buscar por ID usando GET</label>
                <input type="number" id="id" name="id" min="1" placeholder="Ejemplo: 1">
            </div>
            <button type="submit">Buscar</button>
        </form>
    </section>
    <section class="card">
        <h2>Lista de clientes</h2>
        <table>
            <thead>
            <tr>
                <th>ID</th><th>Nombre</th><th>Correo</th><th>Teléfono</th><th>Dirección</th><th>Fecha registro</th><th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <% if (clientes == null || clientes.isEmpty()) { %>
                <tr><td colspan="7">No hay clientes para mostrar.</td></tr>
            <% } else { %>
                <% for (Cliente cliente : clientes) { %>
                    <tr>
                        <td><%= cliente.getId() %></td>
                        <td><%= cliente.getNombre() %></td>
                        <td><%= cliente.getCorreo() %></td>
                        <td><%= cliente.getTelefono() %></td>
                        <td><%= cliente.getDireccion() %></td>
                        <td><%= cliente.getFechaRegistro() %></td>
                        <td>
                            <a href="<%= request.getContextPath() %>/clientes?accion=editar&id=<%= cliente.getId() %>">Editar</a>
                            <form class="inline-form" action="<%= request.getContextPath() %>/clientes" method="post" onsubmit="return confirm('¿Desea eliminar este cliente?');">
                                <input type="hidden" name="accion" value="eliminar">
                                <input type="hidden" name="id" value="<%= cliente.getId() %>">
                                <button class="delete-button" type="submit">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
