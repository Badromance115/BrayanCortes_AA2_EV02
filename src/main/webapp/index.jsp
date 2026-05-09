<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>GA7-220501096-AA2-EV02</title>
    <link rel="stylesheet" href="assets/styles.css">
</head>
<body>
<header>
    <h1>GA7-220501096-AA2-EV02</h1>
    <p>Módulo web de gestión de clientes con Servlets, JSP, HTML, GET y POST.</p>
</header>
<main>
    <section class="card">
        <h2>Inicio del módulo web</h2>
        <p>Esta aplicación permite consultar, buscar, insertar, actualizar y eliminar clientes usando Java Web.</p>
        <div class="actions">
            <a href="<%= request.getContextPath() %>/clientes">Ir al módulo de clientes</a>
            <a class="secondary" href="<%= request.getContextPath() %>/formulario-busqueda.html">Formulario HTML de búsqueda GET</a>
        </div>
    </section>
</main>
</body>
</html>
