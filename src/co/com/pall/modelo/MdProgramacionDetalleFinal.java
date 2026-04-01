/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.pall.modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USER
 */
@Entity
@Table(name = "md_programacion_detalle_final")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdProgramacionDetalleFinal.findAll", query = "SELECT m FROM MdProgramacionDetalleFinal m")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeCodigo", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeCodigo = :prdeCodigo")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeProdCodigo", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeProdCodigo = :prdeProdCodigo")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeCantidad", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeCantidad = :prdeCantidad")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeCantidadRecibida", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeCantidadRecibida = :prdeCantidadRecibida")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeFechaVencimiento", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeFechaVencimiento = :prdeFechaVencimiento")
    , @NamedQuery(name = "MdProgramacionDetalleFinal.findByPrdeLoteCodigo", query = "SELECT m FROM MdProgramacionDetalleFinal m WHERE m.prdeLoteCodigo = :prdeLoteCodigo")})
public class MdProgramacionDetalleFinal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "prde_codigo")
    private String prdeCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_prod_codigo")
    private short prdeProdCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_cantidad")
    private int prdeCantidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_cantidad_recibida")
    private int prdeCantidadRecibida;
    @Column(name = "prde_fecha_vencimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date prdeFechaVencimiento;
    @Column(name = "prde_lote_codigo")
    private Integer prdeLoteCodigo;
    @JoinColumn(name = "prde_prog_codigo", referencedColumnName = "prog_codigo")
    @ManyToOne(optional = false)
    private MdProgramacionFinal prdeProgCodigo;

    public MdProgramacionDetalleFinal() {
    }

    public MdProgramacionDetalleFinal(String prdeCodigo) {
        this.prdeCodigo = prdeCodigo;
    }

    public MdProgramacionDetalleFinal(String prdeCodigo, short prdeProdCodigo, int prdeCantidad, int prdeCantidadRecibida) {
        this.prdeCodigo = prdeCodigo;
        this.prdeProdCodigo = prdeProdCodigo;
        this.prdeCantidad = prdeCantidad;
        this.prdeCantidadRecibida = prdeCantidadRecibida;
    }

    public String getPrdeCodigo() {
        return prdeCodigo;
    }

    public void setPrdeCodigo(String prdeCodigo) {
        this.prdeCodigo = prdeCodigo;
    }

    public short getPrdeProdCodigo() {
        return prdeProdCodigo;
    }

    public void setPrdeProdCodigo(short prdeProdCodigo) {
        this.prdeProdCodigo = prdeProdCodigo;
    }

    public int getPrdeCantidad() {
        return prdeCantidad;
    }

    public void setPrdeCantidad(int prdeCantidad) {
        this.prdeCantidad = prdeCantidad;
    }

    public int getPrdeCantidadRecibida() {
        return prdeCantidadRecibida;
    }

    public void setPrdeCantidadRecibida(int prdeCantidadRecibida) {
        this.prdeCantidadRecibida = prdeCantidadRecibida;
    }

    public Date getPrdeFechaVencimiento() {
        return prdeFechaVencimiento;
    }

    public void setPrdeFechaVencimiento(Date prdeFechaVencimiento) {
        this.prdeFechaVencimiento = prdeFechaVencimiento;
    }

    public Integer getPrdeLoteCodigo() {
        return prdeLoteCodigo;
    }

    public void setPrdeLoteCodigo(Integer prdeLoteCodigo) {
        this.prdeLoteCodigo = prdeLoteCodigo;
    }

    public MdProgramacionFinal getPrdeProgCodigo() {
        return prdeProgCodigo;
    }

    public void setPrdeProgCodigo(MdProgramacionFinal prdeProgCodigo) {
        this.prdeProgCodigo = prdeProgCodigo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (prdeCodigo != null ? prdeCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdProgramacionDetalleFinal)) {
            return false;
        }
        MdProgramacionDetalleFinal other = (MdProgramacionDetalleFinal) object;
        if ((this.prdeCodigo == null && other.prdeCodigo != null) || (this.prdeCodigo != null && !this.prdeCodigo.equals(other.prdeCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.pall.modelo.MdProgramacionDetalleFinal[ prdeCodigo=" + prdeCodigo + " ]";
    }
    
}
