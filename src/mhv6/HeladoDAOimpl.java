/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mhv6;
import java.sql.*;

public class HeladoDAOimpl implements IHeladoDAO, AutoCloseable {
    private Connection conn;
    private final String URL = "jdbc:sqlite:BD/helados.db";

    public HeladoDAOimpl() throws Exception {
        Class.forName("org.sqlite.JDBC");
        this.conn = DriverManager.getConnection(URL);
    }

    @Override
    public void mostrarCatalogo() throws Exception {
        String sql = "SELECT * FROM HELADO";
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            System.out.println("\n--- CATÁLOGO DE HELADOS ---");
            while (rs.next()) {
                System.out.printf("[%s] %s - %.2f€ (Stock: %d)\n", 
                    rs.getString("posicion"), rs.getString("nombre"), 
                    rs.getDouble("precio"), rs.getInt("cantidad"));
            }
        }
    }

    @Override
    public Helado buscarPorPosicion(String pos) throws Exception {
        String sql = "SELECT * FROM HELADO WHERE posicion = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pos);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Helado(rs.getString("posicion"), rs.getString("nombre"),
                                      rs.getDouble("precio"), rs.getString("tipo"), rs.getInt("cantidad"));
                }
            }
        }
        return null;
    }

    @Override
    public void actualizarStock(String pos, int nuevoStock) throws Exception {
        String sql = "UPDATE HELADO SET cantidad = ? WHERE posicion = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setString(2, pos);
            ps.executeUpdate();
        }
    }

    @Override
    public void insertarVenta(Helado h) throws Exception {
        String sql = "INSERT INTO VENTA (posicion, nombre, precio, tipo, cantidad, fecha_hora) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, h.getPosicion());
            ps.setString(2, h.getNombre());
            ps.setDouble(3, h.getPrecio());
            ps.setString(4, h.getTipo());
            ps.setInt(5, 1);
            ps.setString(6, java.time.LocalDateTime.now().toString());
            ps.executeUpdate();
        }
    }

    @Override
    public double obtenerTotalVentas() throws Exception {
        String sql = "SELECT SUM(precio) FROM VENTA";
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0.0;
        }
    }

    @Override
    public void close() throws Exception {
        if (conn != null) conn.close();
    }
}
