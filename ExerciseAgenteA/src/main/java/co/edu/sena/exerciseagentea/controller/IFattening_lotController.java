/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Fattening_lot;
import java.util.List;

/**
 * Fecha: 02 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: interface controlador Fattening_lot 
 */
public interface IFattening_lotController {
    public void insert(Fattening_lot fattening_lot) throws Exception;
    public void update(Fattening_lot fattening_lot) throws Exception;
    public void delete(int id) throws Exception;
    public Fattening_lot find(int id) throws Exception;
    public List<Fattening_lot> findAll() throws Exception;
}