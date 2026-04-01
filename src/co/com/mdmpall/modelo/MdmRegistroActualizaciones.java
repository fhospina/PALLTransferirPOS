/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.modelo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author fhospina
 */
@Entity
@Table(name = "mdm_registro_actualizaciones")
@XmlRootElement
public class MdmRegistroActualizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "reac_codigo")
    private Integer reacCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "reac_tiac_codigo")
    private int reacTiacCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "reac_usua_codigo_registro")
    private int reacUsuaCodigoRegistro;
    @Column(name = "reac_fecha_actualizar")
    @Temporal(TemporalType.DATE)
    private Date reacFechaActualizar;
    @Column(name = "reac_fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date reacFechaRegistro;
    @OneToMany(mappedBy = "radeReacCodigo")
    private List<MdmRegistroActualizacionesDetalle> mdmRegistroActualizacionesDetalleList;

    public MdmRegistroActualizaciones() {
    }

    public MdmRegistroActualizaciones(Integer reacCodigo) {
        this.reacCodigo = reacCodigo;
    }

    public Integer getReacCodigo() {
        return reacCodigo;
    }

    public void setReacCodigo(Integer reacCodigo) {
        this.reacCodigo = reacCodigo;
    }

    public int getReacTiacCodigo() {
        return reacTiacCodigo;
    }

    public void setReacTiacCodigo(int reacTiacCodigo) {
        this.reacTiacCodigo = reacTiacCodigo;
    }

    public Date getReacFechaActualizar() {
        return reacFechaActualizar;
    }

    public void setReacFechaActualizar(Date reacFechaActualizar) {
        this.reacFechaActualizar = reacFechaActualizar;
    }

    public int getReacUsuaCodigoRegistro() {
        return reacUsuaCodigoRegistro;
    }

    public void setReacUsuaCodigoRegistro(int reacUsuaCodigoRegistro) {
        this.reacUsuaCodigoRegistro = reacUsuaCodigoRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (reacCodigo != null ? reacCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdmRegistroActualizaciones)) {
            return false;
        }
        MdmRegistroActualizaciones other = (MdmRegistroActualizaciones) object;
        if ((this.reacCodigo == null && other.reacCodigo != null) || (this.reacCodigo != null && !this.reacCodigo.equals(other.reacCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.mdmpall.modelo.MdmRegistroActualizaciones[ reacCodigo=" + reacCodigo + " ]";
    }

    public Date getReacFechaRegistro() {
        return reacFechaRegistro;
    }

    public void setReacFechaRegistro(Date reacFechaRegistro) {
        this.reacFechaRegistro = reacFechaRegistro;
    }

    @XmlTransient
    public List<MdmRegistroActualizacionesDetalle> getMdmRegistroActualizacionesDetalleList() {
        return mdmRegistroActualizacionesDetalleList;
    }

    public void setMdmRegistroActualizacionesDetalleList(List<MdmRegistroActualizacionesDetalle> mdmRegistroActualizacionesDetalleList) {
        this.mdmRegistroActualizacionesDetalleList = mdmRegistroActualizacionesDetalleList;
    }

    public void setReacUsuaCodigoRegistro(short reacUsuaCodigoRegistro) {
        this.reacUsuaCodigoRegistro = reacUsuaCodigoRegistro;
    }
    
}
