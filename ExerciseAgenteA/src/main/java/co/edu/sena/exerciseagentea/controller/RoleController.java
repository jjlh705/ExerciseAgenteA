/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Role;
import co.edu.sena.exerciseagentea.persistence.RoleFacade;
import java.util.List;

/**
 * Fecha: 26 / 11 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: controlador rol
 */
public class RoleController implements IRoleController{

    private RoleFacade roleFacade = new RoleFacade();
    
    @Override
    public Role find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return roleFacade.find(id);
    }

    @Override
    public List<Role> findAll() throws Exception {
        return roleFacade.findAll();
    }
    
}
