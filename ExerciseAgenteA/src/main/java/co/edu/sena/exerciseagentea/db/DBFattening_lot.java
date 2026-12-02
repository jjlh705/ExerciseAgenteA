/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import co.edu.sena.exerciseagentea.MessageUtils.MessageUtils;
import static co.edu.sena.exerciseagentea.db.DBConnection.connection;
import co.edu.sena.exerciseagentea.model.Fattening_lot;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.model.Shed;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Fecha: 02 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: clase para conexion a tabla Fattening_lot 
 */
public class DBFattening_lot extends DBConnection {
    public void insert(Fattening_lot fatteningLot) {
        String query = "INSERT INTO Fattening_lote (lot_code, birthdate, density, initial_number, final_number, initial_weight, line_id, shed_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            connect();
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setString(1, fatteningLot.getLot_code());
                ps.setDate(2, fatteningLot.getBirthdate());
                ps.setInt(3, fatteningLot.getDensity());
                ps.setInt(4, fatteningLot.getInitial_number());
                ps.setInt(5, fatteningLot.getFinal_number());
                ps.setObject(6, fatteningLot.getInitial_weight());
                ps.setInt(7, fatteningLot.getLine().getId());
                ps.setInt(8, fatteningLot.getShed().getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            MessageUtils.getInstance().showError(
                    "Error al insertar el lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void update(Fattening_lot fatteningLot) {
        String query = "UPDATE Fattening_lote SET lot_code = ?, birthdate = ?, density = ?, initial_number = ?, final_number = ?, initial_weight = ?, line_id = ?, shed_id = ? WHERE id = ?";
        try {
            connect();
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setString(1, fatteningLot.getLot_code());
                ps.setDate(2, fatteningLot.getBirthdate());
                ps.setInt(3, fatteningLot.getDensity());
                ps.setInt(4, fatteningLot.getInitial_number());
                ps.setInt(5, fatteningLot.getFinal_number());
                ps.setObject(6, fatteningLot.getInitial_weight());
                ps.setInt(7, fatteningLot.getLine().getId());
                ps.setInt(8, fatteningLot.getShed().getId());
                ps.setInt(9, fatteningLot.getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al actualizar el lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void delete(int id) {
        String query = "DELETE FROM Fattening_lote WHERE id = ?";
        try {
            connect();
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar el lote: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public List<Fattening_lot> findAll() {
        List<Fattening_lot> result = new ArrayList<>();
        String query = "SELECT * FROM Fattening_lote";
        try {
            connect();
            try (PreparedStatement ps = connection.prepareStatement(query);
                ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(build(rs));
                }
            }
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los lotes: " + e.getMessage());
        } finally {
            disconnect();
        }
        return result;
    }

    public Fattening_lot find(int id) {
        Fattening_lot fatteningLot = null;
        String query = "SELECT * FROM Fattening_lote WHERE id = ?";
        try {
            connect();
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        fatteningLot = build(rs);
                    }
                }
            }
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el lote: " + e.getMessage());
        } finally {
            disconnect();
        }
        return fatteningLot;
    }

    private Fattening_lot build(ResultSet rs) throws SQLException {
        Line line = new Line();
        line.setId(rs.getInt("line_id"));
        Shed shed = new Shed();
        shed.setId(rs.getInt("shed_id"));
        Fattening_lot fatteningLot = new Fattening_lot();
        fatteningLot.setId(rs.getInt("id"));
        fatteningLot.setLot_code(rs.getString("lot_code"));
        fatteningLot.setBirthdate(rs.getDate("birthdate"));
        fatteningLot.setDensity(rs.getInt("density"));
        fatteningLot.setInitial_number(rs.getInt("initial_number"));
        fatteningLot.setFinal_number(rs.getInt("final_number"));      
        double weight = rs.getDouble("initial_weight");
        fatteningLot.setInitial_weight(rs.wasNull() ? null : weight);
        fatteningLot.setLine(line);
        fatteningLot.setShed(shed);
        return fatteningLot;
    }
}