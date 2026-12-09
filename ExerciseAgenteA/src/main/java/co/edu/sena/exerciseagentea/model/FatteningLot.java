/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Aprendiz
 */
@Entity
@Table(name = "fattening_lot")
@NamedQueries({
    @NamedQuery(name = "FatteningLot.findAll", query = "SELECT f FROM FatteningLot f"),
    @NamedQuery(name = "FatteningLot.findById", query = "SELECT f FROM FatteningLot f WHERE f.id = :id"),
    @NamedQuery(name = "FatteningLot.findByLotCode", query = "SELECT f FROM FatteningLot f WHERE f.lotCode = :lotCode"),
    @NamedQuery(name = "FatteningLot.findByBirthdate", query = "SELECT f FROM FatteningLot f WHERE f.birthdate = :birthdate"),
    @NamedQuery(name = "FatteningLot.findByDensity", query = "SELECT f FROM FatteningLot f WHERE f.density = :density"),
    @NamedQuery(name = "FatteningLot.findByInitialNumber", query = "SELECT f FROM FatteningLot f WHERE f.initialNumber = :initialNumber"),
    @NamedQuery(name = "FatteningLot.findByFinalNumber", query = "SELECT f FROM FatteningLot f WHERE f.finalNumber = :finalNumber"),
    @NamedQuery(name = "FatteningLot.findByInitialWeight", query = "SELECT f FROM FatteningLot f WHERE f.initialWeight = :initialWeight")})
public class FatteningLot implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "lot_code")
    private String lotCode;
    @Basic(optional = false)
    @Column(name = "birthdate")
    @Temporal(TemporalType.DATE)
    private Date birthdate;
    @Column(name = "density")
    private Integer density;
    @Column(name = "initial_number")
    private Integer initialNumber;
    @Column(name = "final_number")
    private Integer finalNumber;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "initial_weight")
    private BigDecimal initialWeight;
    @JoinColumn(name = "line_id", referencedColumnName = "id")
    @ManyToOne
    private Line lineId;
    @JoinColumn(name = "shed_id", referencedColumnName = "id")
    @ManyToOne
    private Shed shedId;

    public FatteningLot() {
    }

    public FatteningLot(Integer id) {
        this.id = id;
    }

    public FatteningLot(Integer id, String lotCode, Date birthdate) {
        this.id = id;
        this.lotCode = lotCode;
        this.birthdate = birthdate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLotCode() {
        return lotCode;
    }

    public void setLotCode(String lotCode) {
        this.lotCode = lotCode;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public Integer getDensity() {
        return density;
    }

    public void setDensity(Integer density) {
        this.density = density;
    }

    public Integer getInitialNumber() {
        return initialNumber;
    }

    public void setInitialNumber(Integer initialNumber) {
        this.initialNumber = initialNumber;
    }

    public Integer getFinalNumber() {
        return finalNumber;
    }

    public void setFinalNumber(Integer finalNumber) {
        this.finalNumber = finalNumber;
    }

    public BigDecimal getInitialWeight() {
        return initialWeight;
    }

    public void setInitialWeight(BigDecimal initialWeight) {
        this.initialWeight = initialWeight;
    }

    public Line getLineId() {
        return lineId;
    }

    public void setLineId(Line lineId) {
        this.lineId = lineId;
    }

    public Shed getShedId() {
        return shedId;
    }

    public void setShedId(Shed shedId) {
        this.shedId = shedId;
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
        if (!(object instanceof FatteningLot)) {
            return false;
        }
        FatteningLot other = (FatteningLot) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.edu.sena.exerciseagentea.model.FatteningLot[ id=" + id + " ]";
    }
    
}
