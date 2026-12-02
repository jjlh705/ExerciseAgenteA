/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.model;

import java.sql.Date;

/**
 * Fecha: 02 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: modelo engorde
 */
public class Fattening_lot {
    private int id;
    private String lot_code;
    private Date birthdate;
    private int density;
    private int initial_number;
    private int final_number;
    private Double initial_weight;
    private Line line_id;
    private Shed shed_id;

    public Fattening_lot() {
    }

    public Fattening_lot(int id, String lot_code, Date birthdate, int density, int initial_number, int final_number, Double initial_weight, Line line_id, Shed shed_id) {
        this.id = id;
        this.lot_code = lot_code;
        this.birthdate = birthdate;
        this.density = density;
        this.initial_number = initial_number;
        this.final_number = final_number;
        this.initial_weight = initial_weight;
        this.line_id = line_id;
        this.shed_id = shed_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLot_code() {
        return lot_code;
    }

    public void setLot_code(String lot_code) {
        this.lot_code = lot_code;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public int getDensity() {
        return density;
    }

    public void setDensity(int density) {
        this.density = density;
    }

    public int getInitial_number() {
        return initial_number;
    }

    public void setInitial_number(int initial_number) {
        this.initial_number = initial_number;
    }

    public int getFinal_number() {
        return final_number;
    }

    public void setFinal_number(int final_number) {
        this.final_number = final_number;
    }

    public Double getInitial_weight() {
        return initial_weight;
    }

    public void setInitial_weight(Double initial_weight) {
        this.initial_weight = initial_weight;
    }

    public Line getLine_id() {
        return line_id;
    }

    public void setLine_id(Line line_id) {
        this.line_id = line_id;
    }

    public Shed getShed_id() {
        return shed_id;
    }

    public void setShed_id(Shed shed_id) {
        this.shed_id = shed_id;
    }

    @Override
    public String toString() {
        return "Fattening_lot{" + "id=" + id + ", lot_code=" + lot_code + ", birthdate=" + birthdate + ", density=" + density + ", initial_number=" + initial_number + ", final_number=" + final_number + ", initial_weight=" + initial_weight + ", line_id=" + line_id + ", shed_id=" + shed_id + '}';
    } 

    public void setLine(Line line) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setShed(Shed shed) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Object getLine() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Object getShed() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
