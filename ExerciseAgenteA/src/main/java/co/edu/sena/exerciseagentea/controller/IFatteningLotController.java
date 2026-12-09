/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

/**
 * Fecha: 03 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: interface controlador lote de engorde
 */
public interface IFatteningLotController {
    public void insert(FatteningLot fatteningLot) throws Exception;
    public void update(FatteningLot fatteningLot) throws Exception;
    public void delete(int id) throws Exception;
    public FatteningLot find(int id) throws Exception;
    public List<FatteningLot> findAll() throws Exception;
}
