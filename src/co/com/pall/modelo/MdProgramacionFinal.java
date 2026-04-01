/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.pall.modelo;

import co.com.mdmpall.modelo.MdmPuntos;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USER
 */
@Entity
@Table(name = "md_programacion_final")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdProgramacionFinal.findAll", query = "SELECT m FROM MdProgramacionFinal m")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progCodigo = :progCodigo")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgDespCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progDespCodigo = :progDespCodigo")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgNumeroDespacho", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progNumeroDespacho = :progNumeroDespacho")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgPuntCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progPuntCodigo = :progPuntCodigo")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgTurnCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progTurnCodigo = :progTurnCodigo")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgEstado", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progEstado = :progEstado")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgFechaDespacho", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progFechaDespacho = :progFechaDespacho")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgTipoDespAutomatico", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progTipoDespAutomatico = :progTipoDespAutomatico")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgUsuaCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progUsuaCodigo = :progUsuaCodigo")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgFechaActualizacion", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progFechaActualizacion = :progFechaActualizacion")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgRecibido", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progRecibido = :progRecibido")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgFechaRecibe", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progFechaRecibe = :progFechaRecibe")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgUsuaCodigoRecibe", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progUsuaCodigoRecibe = :progUsuaCodigoRecibe")
    , @NamedQuery(name = "MdProgramacionFinal.findByProgProgCodigo", query = "SELECT m FROM MdProgramacionFinal m WHERE m.progProgCodigo = :progProgCodigo")})
public class MdProgramacionFinal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "prog_codigo")
    private Integer progCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_desp_codigo")
    private int progDespCodigo;
    @Column(name = "prog_numero_despacho")
    private Integer progNumeroDespacho;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_turn_codigo")
    private int progTurnCodigo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prog_estado")
    private int progEstado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "prog_fecha_despacho")
    private String progFechaDespacho;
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
    @Size(max = 1)
    @Column(name = "prog_recibido")
    private String progRecibido;
    @Column(name = "prog_fecha_recibe")
    @Temporal(TemporalType.TIMESTAMP)
    private Date progFechaRecibe;
    @Column(name = "prog_usua_codigo_recibe")
    private Short progUsuaCodigoRecibe;
    @Column(name = "prog_prog_codigo")
    private Integer progProgCodigo;
    @Column(name = "prog_enviado")
    private int progEnviado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "prdeProgCodigo")
    private List<MdProgramacionDetalleFinal> mdProgramacionDetalleFinalList;
    @JsonIgnore
    @JoinColumn(name = "prog_punt_codigo", referencedColumnName = "punt_codigo")
    @ManyToOne(optional = false)
    private MdmPuntos progPuntCodigo;
    
    private @Transient int progPuntCodigoValor;

    private @Transient String progAccion = "C";


    public MdProgramacionFinal() {
    }

    public MdProgramacionFinal(Integer progCodigo) {
        this.progCodigo = progCodigo;
    }

    public MdProgramacionFinal(Integer progCodigo, int progDespCodigo, int progPuntCodigo, int progTurnCodigo, int progEstado, String progFechaDespacho, int progTipoDespAutomatico, String progUsuaCodigo) {
        this.progCodigo = progCodigo;
        this.progDespCodigo = progDespCodigo;
        this.progTurnCodigo = progTurnCodigo;
        this.progEstado = progEstado;
        this.progFechaDespacho = progFechaDespacho;
        this.progTipoDespAutomatico = progTipoDespAutomatico;
        this.progUsuaCodigo = progUsuaCodigo;
    }

    public Integer getProgCodigo() {
        return progCodigo;
    }

    public void setProgCodigo(Integer progCodigo) {
        this.progCodigo = progCodigo;
    }

    public int getProgDespCodigo() {
        return progDespCodigo;
    }

    public void setProgDespCodigo(int progDespCodigo) {
        this.progDespCodigo = progDespCodigo;
    }

    public Integer getProgNumeroDespacho() {
        return progNumeroDespacho;
    }

    public void setProgNumeroDespacho(Integer progNumeroDespacho) {
        this.progNumeroDespacho = progNumeroDespacho;
    }

    public MdmPuntos getProgPuntCodigo() {
        return progPuntCodigo;
    }

    public void setProgPuntCodigo(MdmPuntos progPuntCodigo) {
        this.progPuntCodigo = progPuntCodigo;
    }

    public int getProgPuntCodigoValor() {
        if (progPuntCodigo != null){
            progPuntCodigoValor = progPuntCodigo.getPuntCodigo();
        }
        return progPuntCodigoValor;
    }

    public void setProgPuntCodigoValor(int progPuntCodigoValor) {
        this.progPuntCodigoValor = progPuntCodigoValor;
    }

    public int getProgTurnCodigo() {
        return progTurnCodigo;
    }

    public void setProgTurnCodigo(int progTurnCodigo) {
        this.progTurnCodigo = progTurnCodigo;
    }

    public int getProgEstado() {
        return progEstado;
    }

    public void setProgEstado(int progEstado) {
        this.progEstado = progEstado;
    }

    public String getProgFechaDespacho() {
        return progFechaDespacho;
    }

    public void setProgFechaDespacho(String progFechaDespacho) {
        this.progFechaDespacho = progFechaDespacho;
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

    public String getProgRecibido() {
        return progRecibido;
    }

    public void setProgRecibido(String progRecibido) {
        this.progRecibido = progRecibido;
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

    public Integer getProgProgCodigo() {
        return progProgCodigo;
    }

    public void setProgProgCodigo(Integer progProgCodigo) {
        this.progProgCodigo = progProgCodigo;
    }

    @XmlTransient
    public List<MdProgramacionDetalleFinal> getMdProgramacionDetalleFinalList() {
        return mdProgramacionDetalleFinalList;
    }

    public void setMdProgramacionDetalleFinalList(List<MdProgramacionDetalleFinal> mdProgramacionDetalleFinalList) {
        this.mdProgramacionDetalleFinalList = mdProgramacionDetalleFinalList;
    }

    public String getProgAccion() {
        return progAccion;
    }

    public void setProgAccion(String progAccion) {
        this.progAccion = progAccion;
    }

    public int getProgEnviado() {
        return progEnviado;
    }

    public void setProgEnviado(int progEnviado) {
        this.progEnviado = progEnviado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (progCodigo != null ? progCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdProgramacionFinal)) {
            return false;
        }
        MdProgramacionFinal other = (MdProgramacionFinal) object;
        if ((this.progCodigo == null && other.progCodigo != null) || (this.progCodigo != null && !this.progCodigo.equals(other.progCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.pall.modelo.MdProgramacionFinal[ progCodigo=" + progCodigo + " ]";
    }
    
}
