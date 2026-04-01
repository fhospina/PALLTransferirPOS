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
@Table(name = "md_programacion_insumos_final")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdProgramacionInsumosFinal.findAll", query = "SELECT m FROM MdProgramacionInsumosFinal m")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progCodigo = :progCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgProcCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progProcCodigo = :progProcCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgPuntCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progPuntCodigo = :progPuntCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgFechaDespacho", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progFechaDespacho = :progFechaDespacho")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgDespCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progDespCodigo = :progDespCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgNumeroDespacho", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progNumeroDespacho = :progNumeroDespacho")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgTipoEnvio", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progTipoEnvio = :progTipoEnvio")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgRecibido", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progRecibido = :progRecibido")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgEstado", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progEstado = :progEstado")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgTipoDespAutomatico", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progTipoDespAutomatico = :progTipoDespAutomatico")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgUsuaCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progUsuaCodigo = :progUsuaCodigo")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgFechaActualizacion", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progFechaActualizacion = :progFechaActualizacion")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgFechaRegistro", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progFechaRegistro = :progFechaRegistro")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgFechaRecibe", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progFechaRecibe = :progFechaRecibe")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgUsuaCodigoRecibe", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progUsuaCodigoRecibe = :progUsuaCodigoRecibe")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgNumFactura", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progNumFactura = :progNumFactura")
    , @NamedQuery(name = "MdProgramacionInsumosFinal.findByProgProgCodigo", query = "SELECT m FROM MdProgramacionInsumosFinal m WHERE m.progProgCodigo = :progProgCodigo")})
public class MdProgramacionInsumosFinal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_codigo")
    private int progCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_proc_codigo")
    private int progProcCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_punt_codigo")
    private int progPuntCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "prog_fecha_despacho")
    private String progFechaDespacho;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_desp_codigo")
    private int progDespCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_numero_despacho")
    private int progNumeroDespacho;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "prog_tipo_envio")
    private String progTipoEnvio;
    @Size(max = 1)
    @Column(name = "prog_recibido")
    private String progRecibido;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_estado")
    private int progEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_tipo_desp_automatico")
    private int progTipoDespAutomatico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "prog_usua_codigo")
    private String progUsuaCodigo;
    @Column(name = "prog_fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date progFechaActualizacion;
    @Column(name = "prog_fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date progFechaRegistro;
    @Column(name = "prog_fecha_recibe")
    @Temporal(TemporalType.TIMESTAMP)
    private Date progFechaRecibe;
    @Column(name = "prog_usua_codigo_recibe")
    private Short progUsuaCodigoRecibe;
    @Size(max = 50)
    @Column(name = "prog_num_factura")
    private String progNumFactura;
    @Column(name = "prog_prog_codigo")
    private Integer progProgCodigo;

    public MdProgramacionInsumosFinal() {
    }

    public int getProgCodigo() {
        return progCodigo;
    }

    public void setProgCodigo(int progCodigo) {
        this.progCodigo = progCodigo;
    }

    public int getProgProcCodigo() {
        return progProcCodigo;
    }

    public void setProgProcCodigo(int progProcCodigo) {
        this.progProcCodigo = progProcCodigo;
    }

    public int getProgPuntCodigo() {
        return progPuntCodigo;
    }

    public void setProgPuntCodigo(int progPuntCodigo) {
        this.progPuntCodigo = progPuntCodigo;
    }

    public String getProgFechaDespacho() {
        return progFechaDespacho;
    }

    public void setProgFechaDespacho(String progFechaDespacho) {
        this.progFechaDespacho = progFechaDespacho;
    }

    public int getProgDespCodigo() {
        return progDespCodigo;
    }

    public void setProgDespCodigo(int progDespCodigo) {
        this.progDespCodigo = progDespCodigo;
    }

    public int getProgNumeroDespacho() {
        return progNumeroDespacho;
    }

    public void setProgNumeroDespacho(int progNumeroDespacho) {
        this.progNumeroDespacho = progNumeroDespacho;
    }

    public String getProgTipoEnvio() {
        return progTipoEnvio;
    }

    public void setProgTipoEnvio(String progTipoEnvio) {
        this.progTipoEnvio = progTipoEnvio;
    }

    public String getProgRecibido() {
        return progRecibido;
    }

    public void setProgRecibido(String progRecibido) {
        this.progRecibido = progRecibido;
    }

    public int getProgEstado() {
        return progEstado;
    }

    public void setProgEstado(int progEstado) {
        this.progEstado = progEstado;
    }

    public int getProgTipoDespAutomatico() {
        return progTipoDespAutomatico;
    }

    public void setProgTipoDespAutomatico(int progTipoDespAutomatico) {
        this.progTipoDespAutomatico = progTipoDespAutomatico;
    }

    public String getProgUsuaCodigo() {
        return progUsuaCodigo;
    }

    public void setProgUsuaCodigo(String progUsuaCodigo) {
        this.progUsuaCodigo = progUsuaCodigo;
    }

    public Date getProgFechaActualizacion() {
        return progFechaActualizacion;
    }

    public void setProgFechaActualizacion(Date progFechaActualizacion) {
        this.progFechaActualizacion = progFechaActualizacion;
    }

    public Date getProgFechaRegistro() {
        return progFechaRegistro;
    }

    public void setProgFechaRegistro(Date progFechaRegistro) {
        this.progFechaRegistro = progFechaRegistro;
    }

    public Date getProgFechaRecibe() {
        return progFechaRecibe;
    }

    public void setProgFechaRecibe(Date progFechaRecibe) {
        this.progFechaRecibe = progFechaRecibe;
    }

    public Short getProgUsuaCodigoRecibe() {
        return progUsuaCodigoRecibe;
    }

    public void setProgUsuaCodigoRecibe(Short progUsuaCodigoRecibe) {
        this.progUsuaCodigoRecibe = progUsuaCodigoRecibe;
    }

    public String getProgNumFactura() {
        return progNumFactura;
    }

    public void setProgNumFactura(String progNumFactura) {
        this.progNumFactura = progNumFactura;
    }

    public Integer getProgProgCodigo() {
        return progProgCodigo;
    }

    public void setProgProgCodigo(Integer progProgCodigo) {
        this.progProgCodigo = progProgCodigo;
    }
    
}
