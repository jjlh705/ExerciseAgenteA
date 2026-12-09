/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.model;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author Aprendiz
 */
@Entity
@Table(name = "shed")
@NamedQueries({
    @NamedQuery(name = "Shed.findAll", query = "SELECT s FROM Shed s"),
    @NamedQuery(name = "Shed.findById", query = "SELECT s FROM Shed s WHERE s.id = :id"),
    @NamedQuery(name = "Shed.findByNumber", query = "SELECT s FROM Shed s WHERE s.number = :number"),
    @NamedQuery(name = "Shed.findByStatus", query = "SELECT s FROM Shed s WHERE s.status = :status")})
public class Shed implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "number")
    private int number;
    @Basic(optional = false)
    @Column(name = "status")
    private String status;
    @OneToMany(mappedBy = "shedId")
    private Collection<FatteningLot> fatteningLotCollection;

    public Shed() {
    }

    public Shed(Integer id) {
        this.id = id;
    }

    public Shed(Integer id, int number, String status) {
        this.id = id;
        this.number = number;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Collection<FatteningLot> getFatteningLotCollection() {
        return fatteningLotCollection;
    }

    public void setFatteningLotCollection(Collection<FatteningLot> fatteningLotCollection) {
        this.fatteningLotCollection = fatteningLotCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Shed)) {
            return false;
        }
        Shed other = (Shed) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return number + "-" + status;
    }
    
}
