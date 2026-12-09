/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import co.edu.sena.exerciseagentea.persistence.FatteningLotFacade;
import java.math.BigDecimal;
import java.util.List;


/**
 * Fecha: 03 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: controlador lote de engorde
 */
public class FatteningLotController implements IFatteningLotController {
    private FatteningLotFacade fatteningLotFacade = new FatteningLotFacade();    

    @Override
    public void insert(FatteningLot fatteningLot) throws Exception {
        if(fatteningLot == null)
        {
            throw new Exception("El lote está vacío");
        }
        
        if("".equals(fatteningLot.getLotCode()))
        {
            throw new Exception("El número de lote es obligatorio");
        }
        
        if(fatteningLot.getBirthdate() == null)
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        
        if(fatteningLot.getDensity() == 0)
        {
            throw new Exception("La densidad es obligatoria");
        }
        
        if(fatteningLot.getInitialNumber() == 0)
        {
            throw new Exception("El número inicial es obligatorio");
        }
        
        if(fatteningLot.getFinalNumber() == 0)
        {
            throw new Exception("El número final es obligatorio");
        }
        
        if(fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber())
        {
            throw new Exception("El número final no puede ser mayor al número inicial");
        }
        
        if(fatteningLot.getInitialWeight() == BigDecimal.ZERO)
        {
            throw new Exception("El peso inicial es obligatorio");
        }        
        
        if(fatteningLot.getLineId() == null)
        {
            throw new Exception("La línea es obligatoria");
        }
        
        if(fatteningLot.getShedId() == null)
        {
            throw new Exception("el galpón es obligatorio");
        }
        
        fatteningLotFacade.create(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) throws Exception {
        if(fatteningLot == null)
        {
            throw new Exception("El lote está vacío");
        }
        
        if(fatteningLot.getId() == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        if("".equals(fatteningLot.getLotCode()))
        {
            throw new Exception("El número de lote es obligatorio");
        }
        
        if(fatteningLot.getBirthdate() == null)
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        
        if(fatteningLot.getDensity() == 0)
        {
            throw new Exception("La densidad es obligatoria");
        }
        
        if(fatteningLot.getInitialNumber() == 0)
        {
            throw new Exception("El número inicial es obligatorio");
        }
        
        if(fatteningLot.getFinalNumber() == 0)
        {
            throw new Exception("El número final es obligatorio");
        }
        
        if(fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber())
        {
            throw new Exception("El número final no puede ser mayor al número inicial");
        }
        
        if(fatteningLot.getInitialWeight() == BigDecimal.ZERO)
        {
            throw new Exception("El peso inicial es obligatorio");
        }        
        
        if(fatteningLot.getLineId() == null)
        {
            throw new Exception("La línea es obligatoria");
        }
        
        if(fatteningLot.getShedId() == null)
        {
            throw new Exception("el galpón es obligatorio");
        }               
        
        //verificar existencia antes de actualizar
        FatteningLot fatteningLotExist = find(fatteningLot.getId());
        if(fatteningLotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        fatteningLotFacade.edit(fatteningLot);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        //verificar existencia de la linea a eliminar
        FatteningLot fatteningLotExist = find(id);
        if(fatteningLotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        fatteningLotFacade.remove(fatteningLotExist);
    }

    @Override
    public FatteningLot find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return fatteningLotFacade.find(id);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception {
        return fatteningLotFacade.findAll();
    }
    
}
