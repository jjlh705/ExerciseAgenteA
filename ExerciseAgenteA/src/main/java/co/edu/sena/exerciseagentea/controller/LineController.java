package co.edu.sena.exerciseagentea.controller;

import java.util.List;
import co.edu.sena.exerciseagentea.data.DataStore;
import co.edu.sena.exerciseagentea.db.DBLine;
import co.edu.sena.exerciseagentea.model.Line;

/**
 * Fecha: 29/10/2026
 * @author Juan José Lozano Holguín
 * Objetivo: Controlar línea
 */
public class LineController implements ILineController {

    private DBLine dbline = new DBLine();

    public static List<Line> lineList = DataStore.getLineList();

    @Override
    public void insert(Line line) throws Exception {

        if (line == null) {
            throw new Exception("La línea está vacía");
        }

        if (line.getName() == null || line.getName().trim().equals("")) {
            throw new Exception("El nombre es obligatorio");
        }

        line.setName(line.getName().trim());

        dbline.insert(line);
    }

    @Override
    public void update(Line line) throws Exception {

        if (line == null) {
            throw new Exception("La línea está vacía");
        }


        if (line.getName() == null || line.getName().trim().equals("")) {
            throw new Exception("El nombre es obligatorio");
        }

        line.setName(line.getName().trim());

        // Verificar existencia de la línea a actualizar
        Line lineExist = find(line.getId());
        if(lineExist == null)
        {
            throw new Exception("No exxiste el registro a actualizar");
        }
    }

    @Override
    public void delete(int id) throws Exception {
        if (id == 0) {
            throw new Exception("El número es obligatorio");
        }

        // Verificar existencia de la línea a eliminar
        Line lineExist = find(id);
        if(lineExist == null)
        {
            throw new Exception("No exxiste el registro a eliminar");
        }
    }

    @Override
    public Line find(int id) throws Exception {
        if (id == 0) {
            throw new Exception("El id es obligatorio");
        }
        
        return dbline.find(id);
    }
    
    @Override
    public List<Line> findAll() throws Exception {
        return dbline.findALL();
    }
}