<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="co.edu.sena.evidenciaweb.model.Cliente" %>
<%
    Cliente cliente = (Cliente) request.getAttribute("cliente");
    boolean esEdicion = cliente != null;
    String titulo = esEdicion ? "Actualizar cliente" : "Registrar cliente";
    String accion = esEdicion ? "actualizar" : "insertar";
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= titulo %></title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/styles.css">
</head>
<body>
<header>
    <h1><%= titulo %></h1>
    <p>Formulario HTML enviado a Servlet mediante método POST.</p>
</header>
<main>
    <section class="card">
        <form action="<%= request.getContextPath() %>/clientes" method="post">
            <input type="hidden" name="accion" value="<%= accion %>">
            <% if (esEdicion) { %>
                <input type="hidden" name="id" value="<%= cliente.getId() %>">
            <% } %>
            <div>
                <label for="nombre">Nombre</label>
                <input type="text" id="nombre" name="nombre" maxlength="80" required value="<%= esEdicion ? cliente.getNombre() : "" %>">
            </div>
            <div>
                <label for="correo">Correo</label>
                <input type="email" id="correo" name="correo" maxlength="120" required value="<%= esEdicion ? cliente.getCorreo() : "" %>">
            </div>
            <div>
                <label for="telefono">Teléfono</label>
                <input type="text" id="telefono" name="telefono" maxlength="30" required value="<%= esEdicion ? cliente.getTelefono() : "" %>">
            </div>
            <div>
                <label for="direccion">Dirección</label>
                <input type="text" id="direccion" name="direccion" maxlength="160" required value="<%= esEdicion ? cliente.getDireccion() : "" %>">
            </div>
            <div class="actions">
                <button type="submit"><%= titulo %></button>
                <a class="secondary" href="<%= request.getContextPath() %>/clientes">Cancelar</a>
            </div>
        </form>
    </section>
</main>
</body>
</html>
