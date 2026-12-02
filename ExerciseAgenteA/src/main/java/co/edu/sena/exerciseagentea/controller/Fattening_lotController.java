/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.db.DBFattening_lot;
import co.edu.sena.exerciseagentea.model.Fattening_lot;
import java.util.List;

/**
 * Fecha: 02 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: controlador Fattening_lot 
 */
public class Fattening_lotController implements IFattening_lotController {
    private final DBFattening_lot dbFattening_lot = new DBFattening_lot();

    @Override
    public void insert(Fattening_lot fattening_lot) throws Exception {
        validarLote(fattening_lot);
        if (fattening_lot.getLot_code() == null | fattening_lot.getLot_code().trim().isEmpty()) {
            throw new Exception("El código del lote es obligatorio");
        }
        dbFattening_lot.insert(fattening_lot);
    }

    @Override
    public void update(Fattening_lot fattening_lot) throws Exception {
        validarLote(fattening_lot);
        if (fattening_lot.getId() <= 0) {
            throw new Exception("El ID es obligatorio");
        }
        if (find(fattening_lot.getId()) == null) {
            throw new Exception("No existe el registro a actualizar");
        }
        dbFattening_lot.update(fattening_lot);
    }

    @Override
    public void delete(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("El ID es obligatorio");
        }
        if (find(id) == null) {
            throw new Exception("No existe el registro a eliminar");
        }
        dbFattening_lot.delete(id);
    }

    @Override
    public Fattening_lot find(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("El ID debe ser mayor que cero");
        }
        return dbFattening_lot.find(id);
    }

    @Override
    public List<Fattening_lot> findAll() throws Exception {
        return dbFattening_lot.findAll();
    }

    private void validarLote(Fattening_lot fattening_lot)
            throws Exception {
        if (fattening_lot == null) {
            throw new Exception("El lote de engorde está vacío");
        }
        if (fattening_lot.getLine() == null || fattening_lot.getShed() == null) {
            throw new Exception("Debe seleccionar una línea y un galpón");
        }
    }
}
