package co.com.mdmpall.modelo;

import co.com.pall.modelo.MdProgramacionFinal;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author fhospina
 */
@Entity
@Table(name = "mdm_puntos")
@XmlRootElement
@NamedNativeQueries({
    @NamedNativeQuery(name = "findAll", query = "SELECT * FROM mdm_puntos m WHERE m.punt_esta_codigo = 0", resultClass = MdmPuntos.class)
 })

//@JsonIdentityInfo(
//  generator = ObjectIdGenerators.PropertyGenerator.class, 
//  property = "puntCodigo")

public class MdmPuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@Size(optional = false)
    ////@NotNull 
    @Column(name = "punt_codigo")
    private Short puntCodigo;
    @Column(name = "punt_nombre")
    private String puntNombre;
    @Column(name = "punt_direccion")
    private String puntDireccion;
    @Column(name = "punt_impresora")
    private String puntImpresora;
    @Column(name = "punt_centro_op")
    private String puntCentroOp;
    @Column(name = "punt_nit")
    private String puntNit;
    @Column(name = "punt_sucursal")
    private String puntSucursal;
    @Column(name = "punt_internet")
    private String puntInternet;
    @Column(name = "punt_nevera")
    private String puntNevera;
    @Column(name = "punt_cafe")
    private String puntCafe;
    @Column(name = "punt_bebidas")
    private String puntBebidas;
    @Column(name = "punt_ip")
    private String puntIp;
    @Column(name = "punt_ip2")
    private String puntIp2;
    @Column(name = "punt_t_domingos")
    private String puntTDomingos;
    @Column(name = "punt_ipservidor_archivos")
    private String puntIpservidorArchivos;
    @Column(name = "punt_nombrehost")
    private String puntNombrehost;

   
    @Column(name = "punt_puerto")
    private Integer puntPuerto;
    
    @Column(name = "punt_ventas_terceros")
    private String puntVentasTerceros;
    
    @Column(name = "punt_base_asignada")
    private Integer puntBaseAsignada;
    
    @Column(name = "punt_base_cajamenor")
    private Integer puntBaseCajamenor;
    
    @Column(name = "punt_maneja_domicilios")
    private String puntManejaDomicilios;
    
   // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "punt_areaM2")
    private Float puntareaM2;
    ////@Basic(optional = false)
    ////@NotNull
    @Column(name = "punt_iddepartamento")
    private int puntIddepartamento;
    //@Basic(optional = false)
    //@NotNull
    @Column(name = "punt_idbodega")
    private int puntIdbodega;
    //@Basic(optional = false)
    //@NotNull
    //@Basic(optional = false)
    //@NotNull
    @Column(name = "punt_caja")
    private short puntCaja;
    //@Basic(optional = false)
    //@NotNull
    @Column(name = "punt_idisp")
    private int puntIdisp;
    //@Basic(optional = false)
    //@NotNull
    @Column(name = "punt_dinerobase_caja")
    private int puntDinerobaseCaja;
    //@Basic(optional = false)
    //@NotNull
    //@Size(min = 1, max = 5)
    @Column(name = "punt_bodegapv")
    private String puntBodegapv;
    //@Basic(optional = false)
    //@NotNull
    //@Size(min = 1, max = 12)
    @Column(name = "punt_fechaapertura")
    private String puntFechaapertura;
    //@Basic(optional = false)
    //@NotNull
    //@Size(min = 1, max = 2)
    @Column(name = "punt_bebidas_bodega")
    private String puntBebidasBodega;
    //@Size(max = 20)
    @Column(name = "punt_ipvpn")
    private String puntIpvpn;
    
    @Basic(optional = false)
    @NotNull
    @Column(name = "punt_esta_codigo")
    private int puntEstaCodigo;
    
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "progPuntCodigo")
    private List<MdProgramacionFinal> programacionList;
    

    public MdmPuntos() {
    }

    public MdmPuntos(Short puntCodigo) {
        this.puntCodigo = puntCodigo;
    }

    public MdmPuntos(Short puntCodigo, String puntNombre, String puntDireccion, short puntCiudCodigo, String puntPrefijo, String puntResolucion, String puntFechares, Short puntRangoini, Short puntRangofin, int puntZ, String puntCentroOp, String puntNit, String puntSucursal, short puntCaja, String puntInternet, String puntNevera, String puntCafe, String puntBebidas, String puntIp, String puntIp2, int puntPuerto, String puntNumEnvio, int puntNumAveria, short puntNumEntrada, short puntNumSalida, short puntNumInvfinal, short puntNumDevcf, short puntNumEntradaInsumos, short puntNumSalidaInsumos, short puntNumEntradaDegustacion, short puntNumSalidaDegustacion, String puntTDomingos, short numAveriapt, String puntIpservidorArchivos, String puntCapuCodigo, String puntNombrehost, int puntVentasTerceros, short puntBaseAsignada, short puntBaseCajamenor, short puntManejaDomicilios) {
        this.puntCodigo = puntCodigo;
        this.puntNombre = puntNombre;
        this.puntDireccion = puntDireccion;
        this.puntCentroOp = puntCentroOp;
        this.puntNit = puntNit;
        this.puntSucursal = puntSucursal;
        this.puntCaja = puntCaja;
        this.puntInternet = puntInternet;
        this.puntNevera = puntNevera;
        this.puntCafe = puntCafe;
        this.puntBebidas = puntBebidas;
        this.puntIp = puntIp;
        this.puntIp2 = puntIp2;
        this.puntPuerto = puntPuerto;
        this.puntIpservidorArchivos = puntIpservidorArchivos;
        this.puntNombrehost = puntNombrehost;
    }

    public Short getPuntCodigo() {
        return puntCodigo;
    }

    public void setPuntCodigo(Short puntCodigo) {
        this.puntCodigo = puntCodigo;
    }

    public String getPuntNombre() {
        return puntNombre;
    }

    public void setPuntNombre(String puntNombre) {
        this.puntNombre = puntNombre;
    }

    public String getPuntDireccion() {
        return puntDireccion;
    }

    public void setPuntDireccion(String puntDireccion) {
        this.puntDireccion = puntDireccion;
    }

    public String getPuntImpresora() {
        return puntImpresora;
    }

    public void setPuntImpresora(String puntImpresora) {
        this.puntImpresora = puntImpresora;
    }

    public String getPuntCentroOp() {
        return puntCentroOp;
    }

    public void setPuntCentroOp(String puntCentroOp) {
        this.puntCentroOp = puntCentroOp;
    }

    public String getPuntNit() {
        return puntNit;
    }

    public void setPuntNit(String puntNit) {
        this.puntNit = puntNit;
    }

    public String getPuntSucursal() {
        return puntSucursal;
    }

    public void setPuntSucursal(String puntSucursal) {
        this.puntSucursal = puntSucursal;
    }

    public short getPuntCaja() {
        return puntCaja;
    }

    public void setPuntCaja(short puntCaja) {
        this.puntCaja = puntCaja;
    }

    public String getPuntInternet() {
        return puntInternet;
    }

    public void setPuntInternet(String puntInternet) {
        this.puntInternet = puntInternet;
    }

    public String getPuntNevera() {
        return puntNevera;
    }

    public void setPuntNevera(String puntNevera) {
        this.puntNevera = puntNevera;
    }

    public String getPuntCafe() {
        return puntCafe;
    }

    public void setPuntCafe(String puntCafe) {
        this.puntCafe = puntCafe;
    }

    public String getPuntBebidas() {
        return puntBebidas;
    }

    public void setPuntBebidas(String puntBebidas) {
        this.puntBebidas = puntBebidas;
    }

    public String getPuntIp() {
        return puntIp;
    }

    public void setPuntIp(String puntIp) {
        this.puntIp = puntIp;
    }

    public String getPuntIp2() {
        return puntIp2;
    }

    public void setPuntIp2(String puntIp2) {
        this.puntIp2 = puntIp2;
    }

    public int getPuntPuerto() {
        return puntPuerto;
    }

    public void setPuntPuerto(int puntPuerto) {
        this.puntPuerto = puntPuerto;
    }

    public String getPuntTDomingos() {
        return puntTDomingos;
    }

    public void setPuntTDomingos(String puntTDomingos) {
        this.puntTDomingos = puntTDomingos;
    }
    public String getPuntIpservidorArchivos() {
        return puntIpservidorArchivos;
    }

    public void setPuntIpservidorArchivos(String puntIpservidorArchivos) {
        this.puntIpservidorArchivos = puntIpservidorArchivos;
    }

    public String getPuntNombrehost() {
        return puntNombrehost;
    }

    public void setPuntNombrehost(String puntNombrehost) {
        this.puntNombrehost = puntNombrehost;
    }

    public int getPuntBaseAsignada() {
        return puntBaseAsignada;
    }

    public void setPuntBaseAsignada(int puntBaseAsignada) {
        this.puntBaseAsignada = puntBaseAsignada;
    }

    public int getPuntBaseCajamenor() {
        return puntBaseCajamenor;
    }

    public void setPuntBaseCajamenor(int puntBaseCajamenor) {
        this.puntBaseCajamenor = puntBaseCajamenor;
    }

    public String getPuntVentasTerceros() {
        return puntVentasTerceros;
    }

    public void setPuntVentasTerceros(String puntVentasTerceros) {
        this.puntVentasTerceros = puntVentasTerceros;
    }

    public String getPuntManejaDomicilios() {
        return puntManejaDomicilios;
    }

    public void setPuntManejaDomicilios(String puntManejaDomicilios) {
        this.puntManejaDomicilios = puntManejaDomicilios;
    }

    public List<MdProgramacionFinal> getProgramacionList() {
        return programacionList;
    }

    public void setProgramacionList(List<MdProgramacionFinal> programacionList) {
        this.programacionList = programacionList;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (puntCodigo != null ? puntCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdmPuntos)) {
            return false;
        }
        MdmPuntos other = (MdmPuntos) object;
        if ((this.puntCodigo == null && other.puntCodigo != null) || (this.puntCodigo != null && !this.puntCodigo.equals(other.puntCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return puntNombre;
    }

    public int getPuntEstaCodigo() {
        return puntEstaCodigo;
    }

    public void setPuntEstaCodigo(int puntEstaCodigo) {
        this.puntEstaCodigo = puntEstaCodigo;
    }

    public int getPuntIddepartamento() {
        return puntIddepartamento;
    }

    public void setPuntIddepartamento(int puntIddepartamento) {
        this.puntIddepartamento = puntIddepartamento;
    }

    public int getPuntIdbodega() {
        return puntIdbodega;
    }

    public void setPuntIdbodega(int puntIdbodega) {
        this.puntIdbodega = puntIdbodega;
    }

    public int getPuntIdisp() {
        return puntIdisp;
    }

    public void setPuntIdisp(int puntIdisp) {
        this.puntIdisp = puntIdisp;
    }

    public int getPuntDinerobaseCaja() {
        return puntDinerobaseCaja;
    }

    public void setPuntDinerobaseCaja(int puntDinerobaseCaja) {
        this.puntDinerobaseCaja = puntDinerobaseCaja;
    }

    public String getPuntBodegapv() {
        return puntBodegapv;
    }

    public void setPuntBodegapv(String puntBodegapv) {
        this.puntBodegapv = puntBodegapv;
    }

    public String getPuntFechaapertura() {
        return puntFechaapertura;
    }

    public void setPuntFechaapertura(String puntFechaapertura) {
        this.puntFechaapertura = puntFechaapertura;
    }

    public String getPuntBebidasBodega() {
        return puntBebidasBodega;
    }

    public void setPuntBebidasBodega(String puntBebidasBodega) {
        this.puntBebidasBodega = puntBebidasBodega;
    }

    public String getPuntIpvpn() {
        return puntIpvpn;
    }

    public void setPuntIpvpn(String puntIpvpn) {
        this.puntIpvpn = puntIpvpn;
    }

    public Float getPuntareaM2() {
        return puntareaM2;
    }

    public void setPuntareaM2(Float puntareaM2) {
        this.puntareaM2 = puntareaM2;
    }

    
}
