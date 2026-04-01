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
@Table(name = "md_programacion_insumos_detalle_final")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findAll", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeCodigo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeCodigo = :prdeCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeProgCodigo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeProgCodigo = :prdeProgCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeTipoInsumo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeTipoInsumo = :prdeTipoInsumo")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeInsuCodigo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeInsuCodigo = :prdeInsuCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeCantidadUnidadesEnviadas", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeCantidadUnidadesEnviadas = :prdeCantidadUnidadesEnviadas")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeCantidadUnidadesRecibidas", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeCantidadUnidadesRecibidas = :prdeCantidadUnidadesRecibidas")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeFechaVencimiento", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeFechaVencimiento = :prdeFechaVencimiento")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeNumeroGrupo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeNumeroGrupo = :prdeNumeroGrupo")
    , @NamedQuery(name = "MdProgramacionInsumosDetalleFinal.findByPrdeLoteCodigo", query = "SELECT m FROM MdProgramacionInsumosDetalleFinal m WHERE m.prdeLoteCodigo = :prdeLoteCodigo")})
public class MdProgramacionInsumosDetalleFinal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "prde_codigo")
    private String prdeCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_prog_codigo")
    private int prdeProgCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_tipo_insumo")
    private boolean prdeTipoInsumo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_insu_codigo")
    private short prdeInsuCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_cantidad_unidades_enviadas")
    private int prdeCantidadUnidadesEnviadas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prde_cantidad_unidades_recibidas")
    private int prdeCantidadUnidadesRecibidas;
    @Column(name = "prde_fecha_vencimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date prdeFechaVencimiento;
    @Column(name = "prde_numero_grupo")
    private Integer prdeNumeroGrupo;
    @Column(name = "prde_lote_codigo")
    private Integer prdeLoteCodigo;

    public MdProgramacionInsumosDetalleFinal() {
    }

    public String getPrdeCodigo() {
        return prdeCodigo;
    }

    public void setPrdeCodigo(String prdeCodigo) {
        this.prdeCodigo = prdeCodigo;
    }

    public int getPrdeProgCodigo() {
        return prdeProgCodigo;
    }

    public void setPrdeProgCodigo(int prdeProgCodigo) {
        this.prdeProgCodigo = prdeProgCodigo;
    }

    public boolean getPrdeTipoInsumo() {
        return prdeTipoInsumo;
    }

    public void setPrdeTipoInsumo(boolean prdeTipoInsumo) {
        this.prdeTipoInsumo = prdeTipoInsumo;
    }

    public short getPrdeInsuCodigo() {
        return prdeInsuCodigo;
    }

    public void setPrdeInsuCodigo(short prdeInsuCodigo) {
        this.prdeInsuCodigo = prdeInsuCodigo;
    }

    public int getPrdeCantidadUnidadesEnviadas() {
        return prdeCantidadUnidadesEnviadas;
    }

    public void setPrdeCantidadUnidadesEnviadas(int prdeCantidadUnidadesEnviadas) {
        this.prdeCantidadUnidadesEnviadas = prdeCantidadUnidadesEnviadas;
    }

    public int getPrdeCantidadUnidadesRecibidas() {
        return prdeCantidadUnidadesRecibidas;
    }

    public void setPrdeCantidadUnidadesRecibidas(int prdeCantidadUnidadesRecibidas) {
        this.prdeCantidadUnidadesRecibidas = prdeCantidadUnidadesRecibidas;
    }

    public Date getPrdeFechaVencimiento() {
        return prdeFechaVencimiento;
    }

    public void setPrdeFechaVencimiento(Date prdeFechaVencimiento) {
        this.prdeFechaVencimiento = prdeFechaVencimiento;
    }

    public Integer getPrdeNumeroGrupo() {
        return prdeNumeroGrupo;
    }

    public void setPrdeNumeroGrupo(Integer prdeNumeroGrupo) {
        this.prdeNumeroGrupo = prdeNumeroGrupo;
    }

    public Integer getPrdeLoteCodigo() {
        return prdeLoteCodigo;
    }

    public void setPrdeLoteCodigo(Integer prdeLoteCodigo) {
        this.prdeLoteCodigo = prdeLoteCodigo;
    }
    
}
