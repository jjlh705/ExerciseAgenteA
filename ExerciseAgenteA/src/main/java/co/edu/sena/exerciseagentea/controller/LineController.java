/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.persistence.LineFacade;
import java.util.List;

/**
 * Fecha: 29 / 10 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: controlador linea
 */
public class LineController implements ILineController {
    private LineFacade lineFacade = new LineFacade();

    @Override
    public void insert(Line line) throws Exception {
        if(line == null)
        {
            throw new Exception("La Línea está vacía");
        }
        
        if("".equals(line.getName()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        lineFacade.create(line);
    }

    @Override
    public void update(Line line) throws Exception {
        if(line == null)
        {
            throw new Exception("La Línea está vacía");
        }
        
        if(line.getId() == 0)
        {
            throw new Exception("El Id es obligatorio");
        }
        
        if("".equals(line.getName()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        //verificar existencia de la linea a actualizar
        Line lineExist = find(line.getId());
        if(lineExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        lineFacade.edit(line);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        //verificar existencia de la linea a eliminar
        Line lineExist = find(id);
        if(lineExist == null)
        {
            throw new Exception("No existe el registro a eliminar");
        }
        
        lineFacade.remove(lineExist);
    }

    @Override
    public Line find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return lineFacade.find(id);
    }

    @Override
    public List<Line> findAll() throws Exception {
        return lineFacade.findAll();
    }
    
}
