package co.edu.sena.evidenciaweb.dao;

import co.edu.sena.evidenciaweb.config.DatabaseConnection;
import co.edu.sena.evidenciaweb.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteDAO {

    public boolean insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nombre, correo, telefono, direccion) VALUES (?, ?, ?, ?)";
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, cliente.getNombre());
            sentencia.setString(2, cliente.getCorreo());
            sentencia.setString(3, cliente.getTelefono());
            sentencia.setString(4, cliente.getDireccion());
            return sentencia.executeUpdate() > 0;
        }
    }

    public List<Cliente> consultarTodos() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id, nombre, correo, telefono, direccion, fecha_registro FROM clientes ORDER BY id";
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                clientes.add(mapearCliente(resultado));
            }
        }
        return clientes;
    }

    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, correo, telefono, direccion, fecha_registro FROM clientes WHERE id = ?";
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearCliente(resultado));
                }
            }
        }
        return Optional.empty();
    }

    public boolean actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombre = ?, correo = ?, telefono = ?, direccion = ? WHERE id = ?";
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, cliente.getNombre());
            sentencia.setString(2, cliente.getCorreo());
            sentencia.setString(3, cliente.getTelefono());
            sentencia.setString(4, cliente.getDireccion());
            sentencia.setInt(5, cliente.getId());
            return sentencia.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (Connection conexion = DatabaseConnection.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;
        }
    }

    private Cliente mapearCliente(ResultSet resultado) throws SQLException {
        Timestamp fechaRegistro = resultado.getTimestamp("fecha_registro");
        return new Cliente(
                resultado.getInt("id"),
                resultado.getString("nombre"),
                resultado.getString("correo"),
                resultado.getString("telefono"),
                resultado.getString("direccion"),
                fechaRegistro == null ? null : fechaRegistro.toLocalDateTime()
        );
    }
}
