/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

/**
 * Fecha: 02 / 12 / 2026
 * @author Juan José Lozano Holguín
Objetivo: interface controlador FatteningLot 
 */
public interface IFatteningLotController {
    public void insert(FatteningLot fattening_lot) throws Exception;
    public void update(FatteningLot fattening_lot) throws Exception;
    public void delete(int id) throws Exception;
    public FatteningLot find(int id) throws Exception;
    public List<FatteningLot> findAll() throws Exception;
}