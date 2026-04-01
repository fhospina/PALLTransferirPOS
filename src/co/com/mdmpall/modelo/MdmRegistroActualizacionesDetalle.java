/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.modelo;

import java.io.Serializable;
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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Usuario
 */
@Entity
@Table(name = "mdm_registro_actualizaciones_detalle")
@XmlRootElement
public class MdmRegistroActualizacionesDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "rade_codigo")
    private Integer radeCodigo;
    @Column(name = "rade_punt_codigo")
    private Short radePuntCodigo;
    @Size(max = 100)
    @Column(name = "rade_opcion")
    private String radeOpcion;
    @Column(name = "rade_cantidad_reintentos")
    private int radeCantidadReintentos;
    @Size(max = 1)
    @Column(name = "rade_estado")
    private String radeEstado;
    @Column(name = "rade_fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date radeFechaActualizacion;
    @JoinColumn(name = "rade_reac_codigo", referencedColumnName = "reac_codigo")
    @ManyToOne
    private MdmRegistroActualizaciones radeReacCodigo;

    public MdmRegistroActualizacionesDetalle() {
    }

    public MdmRegistroActualizacionesDetalle(Integer radeCodigo) {
        this.radeCodigo = radeCodigo;
    }

    public Integer getRadeCodigo() {
        return radeCodigo;
    }

    public void setRadeCodigo(Integer radeCodigo) {
        this.radeCodigo = radeCodigo;
    }

    public Short getRadePuntCodigo() {
        return radePuntCodigo;
    }

    public void setRadePuntCodigo(Short radePuntCodigo) {
        this.radePuntCodigo = radePuntCodigo;
    }

    public MdmRegistroActualizaciones getRadeReacCodigo() {
        return radeReacCodigo;
    }

    public void setRadeReacCodigo(MdmRegistroActualizaciones radeReacCodigo) {
        this.radeReacCodigo = radeReacCodigo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (radeCodigo != null ? radeCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdmRegistroActualizacionesDetalle)) {
            return false;
        }
        MdmRegistroActualizacionesDetalle other = (MdmRegistroActualizacionesDetalle) object;
        if ((this.radeCodigo == null && other.radeCodigo != null) || (this.radeCodigo != null && !this.radeCodigo.equals(other.radeCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.mdmpall.modelo.MdmRegistroActualizacionesDetalle[ radeCodigo=" + radeCodigo + " ]";
    }

    public String getRadeOpcion() {
        return radeOpcion;
    }

    public void setRadeOpcion(String radeOpcion) {
        this.radeOpcion = radeOpcion;
    }

    public int getRadeCantidadReintentos() {
        return radeCantidadReintentos;
    }

    public void setRadeCantidadReintentos(int radeCantidadReintentos) {
        this.radeCantidadReintentos = radeCantidadReintentos;
    }

    public String getRadeEstado() {
        return radeEstado;
    }

    public void setRadeEstado(String radeEstado) {
        this.radeEstado = radeEstado;
    }

    public Date getRadeFechaActualizacion() {
        return radeFechaActualizacion;
    }

    public void setRadeFechaActualizacion(Date radeFechaActualizacion) {
        this.radeFechaActualizacion = radeFechaActualizacion;
    }

}
