package rotechnax10em.dao;

import rotechnax10em.model.Consumo;
import rotechnax10em.database.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsumoDAO {

    public boolean insertar(Consumo c) {
        String sql = "INSERT INTO consumo (animal, dispensador, cantidad, fecha) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getAnimal());
            stmt.setString(2, c.getDispensador());
            stmt.setDouble(3, c.getCantidad());
            stmt.setString(4, c.getFecha());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error Insertar: " + e.getMessage());
            return false;
        }
    }

    public List<Consumo> consultarTodos() {
        List<Consumo> lista = new ArrayList<>();
        String sql = "SELECT * FROM consumo";

        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Consumo c = new Consumo(
                    rs.getInt("id"),
                    rs.getString("animal"),
                    rs.getString("dispensador"),
                    rs.getDouble("cantidad"),
                    rs.getString("fecha")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error Consultar: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Consumo c) {
        String sql = "UPDATE consumo SET animal=?, dispensador=?, cantidad=?, fecha=? WHERE id=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getAnimal());
            stmt.setString(2, c.getDispensador());
            stmt.setDouble(3, c.getCantidad());
            stmt.setString(4, c.getFecha());
            stmt.setInt(5, c.getId());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error Actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM consumo WHERE id=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error Eliminar: " + e.getMessage());
            return false;
        }
    }
}