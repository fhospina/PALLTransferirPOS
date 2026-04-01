/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.modelo;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author fhospina
 */
@Entity
@Table(name = "mdm_config")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MdmConfig.findAll", query = "SELECT m FROM MdmConfig m")
    , @NamedQuery(name = "MdmConfig.findByConfCodigo", query = "SELECT m FROM MdmConfig m WHERE m.confCodigo = :confCodigo")})
public class MdmConfig implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "conf_codigo")
    private Integer confCodigo;
    @Size(max = 150)
    @Column(name = "conf_url_mdm")
    private String confUrlMdm;
    @Size(max = 150)
    @Column(name = "conf_url_pos")
    private String confUrlPos;

    public MdmConfig() {
    }

    public MdmConfig(Integer confCodigo) {
        this.confCodigo = confCodigo;
    }

    public int getConfCodigo() {
        return confCodigo;
    }

    public void setConfCodigo(int confCodigo) {
        this.confCodigo = confCodigo;
    }

    public String getConfUrlMdm() {
        return confUrlMdm;
    }

    public void setConfUrlMdm(String confUrlMdm) {
        this.confUrlMdm = confUrlMdm;
    }

    public String getConfUrlPos() {
        return confUrlPos;
    }

    public void setConfUrlPos(String confUrlPos) {
        this.confUrlPos = confUrlPos;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (confCodigo != null ? confCodigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MdmConfig)) {
            return false;
        }
        MdmConfig other = (MdmConfig) object;
        if ((this.confCodigo == null && other.confCodigo != null) || (this.confCodigo != null && !this.confCodigo.equals(other.confCodigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.mdmpall.modelo.MdmConfig[ confCodigo=" + confCodigo + " ]";
    }
    
}
