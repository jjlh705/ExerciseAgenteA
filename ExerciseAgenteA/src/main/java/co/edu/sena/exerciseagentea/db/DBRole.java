/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import co.edu.sena.exerciseagentea.MessageUtils.MessageUtils;
import static co.edu.sena.exerciseagentea.db.DBConnection.connection;
import static co.edu.sena.exerciseagentea.db.DBConnection.statement;
import co.edu.sena.exerciseagentea.model.Role;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Fecha: 26 / 11 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: clase para conexion a tabla role
 */
public class DBRole extends DBConnection{
    
    public List<Role> findAll()
    {
        List<Role> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from role";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            
            while(resultSet.next())
            {
                Role role = new Role(resultSet.getInt("id"), resultSet.getString("name"));
                result.add(role);
            }
            
            resultSet.close();
            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los roles " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return result;
    }
    
    public Role find(int id)
    {
        Role role = null;
        try {
            connect();
            String query = "select * from role where id = ?";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next())
            {
                role = new Role(resultSet.getInt("id"), resultSet.getString("name"));                
            }
            
            resultSet.close();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el rol " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return role;
    }

    public List<Role> findALL() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
