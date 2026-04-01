/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.control;

import co.com.mdmpall.modelo.MdmConfig;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author fhospina
 */
@Stateless
public class MdmConfigFacade extends AbstractFacade<MdmConfig> {

    //@PersistenceContext(unitName = "PALLMDMPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MdmConfigFacade() {
        super(MdmConfig.class);
    }
    
}
