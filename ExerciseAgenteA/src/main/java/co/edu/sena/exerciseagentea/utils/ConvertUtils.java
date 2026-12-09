/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 * Fecha: 09 / 12 / 2026
 * @author Juan José Loznao Holguín
 * Objetivo:_ utilería para conversion de datos
 */
public class ConvertUtils {
    public static  ConvertUtils instance = null;
    
    public ConvertUtils() {
    }

    public static ConvertUtils getInstance(){
        if(instance == null)
        {
            instance = new ConvertUtils();
        }
        
        return instance;
    }
    
    /**
     * convierte un dato de localdate a date
     * @param localDate
     * @return 
     */
    public Date localDateToDate(LocalDate localDate)
    {
       return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
    
    /**
     * convierte un dato de date a localdate
     * @param date
     * @return 
     */
    public LocalDate dateToLocalDate(Date  date)
    {
        return date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }
}
