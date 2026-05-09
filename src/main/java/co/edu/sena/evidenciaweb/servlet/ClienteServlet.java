package co.edu.sena.evidenciaweb.servlet;

import co.edu.sena.evidenciaweb.dao.ClienteDAO;
import co.edu.sena.evidenciaweb.model.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet("/clientes")
public class ClienteServlet extends HttpServlet {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        accion = accion == null ? "listar" : accion;
        try {
            switch (accion) {
                case "nuevo" -> mostrarFormularioNuevo(request, response);
                case "editar" -> mostrarFormularioEditar(request, response);
                case "buscar" -> buscarCliente(request, response);
                default -> listarClientes(request, response);
            }
        } catch (SQLException | NumberFormatException excepcion) {
            request.setAttribute("error", "Error: " + excepcion.getMessage());
            request.getRequestDispatcher("/clientes.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        try {
            switch (accion) {
                case "insertar" -> insertarCliente(request, response);
                case "actualizar" -> actualizarCliente(request, response);
                case "eliminar" -> eliminarCliente(request, response);
                default -> response.sendRedirect(request.getContextPath() + "/clientes");
            }
        } catch (SQLException | NumberFormatException excepcion) {
            request.setAttribute("error", "Error: " + excepcion.getMessage());
            request.getRequestDispatcher("/clientes.jsp").forward(request, response);
        }
    }

    private void listarClientes(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        request.setAttribute("clientes", clienteDAO.consultarTodos());
        request.getRequestDispatcher("/clientes.jsp").forward(request, response);
    }

    private void buscarCliente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        String idTexto = request.getParameter("id");
        if (idTexto == null || idTexto.isBlank()) {
            listarClientes(request, response);
            return;
        }
        int id = Integer.parseInt(idTexto);
        Optional<Cliente> cliente = clienteDAO.buscarPorId(id);
        request.setAttribute("clientes", cliente.map(List::of).orElseGet(List::of));
        if (cliente.isEmpty()) {
            request.setAttribute("error", "No se encontró un cliente con el ID " + id + ".");
        }
        request.getRequestDispatcher("/clientes.jsp").forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/formulario-cliente.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Optional<Cliente> cliente = clienteDAO.buscarPorId(id);
        if (cliente.isPresent()) {
            request.setAttribute("cliente", cliente.get());
            request.getRequestDispatcher("/formulario-cliente.jsp").forward(request, response);
        } else {
            redireccionarConMensaje(response, request, "No se encontró el cliente seleccionado.");
        }
    }

    private void insertarCliente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        clienteDAO.insertar(construirClienteDesdeFormulario(request));
        redireccionarConMensaje(response, request, "Cliente insertado correctamente.");
    }

    private void actualizarCliente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        Cliente cliente = construirClienteDesdeFormulario(request);
        cliente.setId(Integer.parseInt(request.getParameter("id")));
        clienteDAO.actualizar(cliente);
        redireccionarConMensaje(response, request, "Cliente actualizado correctamente.");
    }

    private void eliminarCliente(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        clienteDAO.eliminar(id);
        redireccionarConMensaje(response, request, "Cliente eliminado correctamente.");
    }

    private Cliente construirClienteDesdeFormulario(HttpServletRequest request) {
        return new Cliente(
                request.getParameter("nombre").trim(),
                request.getParameter("correo").trim(),
                request.getParameter("telefono").trim(),
                request.getParameter("direccion").trim()
        );
    }

    private void redireccionarConMensaje(HttpServletResponse response, HttpServletRequest request, String mensaje)
            throws IOException {
        String mensajeCodificado = URLEncoder.encode(mensaje, StandardCharsets.UTF_8);
        response.sendRedirect(request.getContextPath() + "/clientes?mensaje=" + mensajeCodificado);
    }
}
