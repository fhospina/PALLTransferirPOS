/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.control;

import co.com.mdmpall.modelo.MdmPuntos;
import co.com.mdmpall.modelo.MdmRegistroActualizaciones;
import co.com.pall.modelo.MdProgramacionFinal;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

/**
 *
 * @author fhospina
 */
public abstract class AbstractFacade<T> {

    private Class<T> entityClass;
    private javax.persistence.EntityManagerFactory factory;
    private EntityManager em;
    private EntityTransaction entityTransaction;
    private static final String PERSISTENCE_UNIT_NAME = "PALLMDMPU";

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
        this.conexion();
    }

    protected abstract EntityManager getEntityManager();

    private void conexion() {
        try {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            em = factory.createEntityManager();
            entityTransaction = em.getTransaction();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void create(T entity) {
        em.persist(entity);
        em.flush();
    }

    public void edit(T entity) {
        entityTransaction.begin();
        em.merge(entity);
        entityTransaction.commit();
    }

    public void remove(T entity) {
        em.remove(getEntityManager().merge(entity));
    }

    public T find(Object id) {
        return em.find(entityClass, id);
    }

    public List<T> findAll() {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        return em.createQuery(cq).getResultList();
    }

    public List<T> findNativeAll() {
        javax.persistence.Query query = em.createNamedQuery("findAll");
        return query.getResultList();
    }

    public List<T> findRange(int[] range) {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        javax.persistence.Query q = getEntityManager().createQuery(cq);
        q.setMaxResults(range[1] - range[0] + 1);
        q.setFirstResult(range[0]);
        return q.getResultList();
    }

    public int count() {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        javax.persistence.criteria.Root<T> rt = cq.from(entityClass);
        cq.select(getEntityManager().getCriteriaBuilder().count(rt));
        javax.persistence.Query q = getEntityManager().createQuery(cq);
        return ((Long) q.getSingleResult()).intValue();
    }

    public List consultaPrimerayUltimaFacturaDiariaPos(String fecha) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "select min(fact_numero)minf,max(fact_numero)maxf from mdm_factura f where f.fact_periodo = ?";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, fecha);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }

    public List datosPuntos(String fecha) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "select f.fact_punt_codigo, date_format(f.fact_periodo, '%Y%m%d'), p.punt_idbodega, p.punt_centro_op, p.punt_nit, p.punt_sucursal, p.punt_bodegapv " +
                "from mdm_factura f, mdm_puntos p " +
                "where f.fact_punt_codigo =  p.punt_codigo " +
                "and f.fact_periodo = ? " +
                "group by f.fact_punt_codigo, f.fact_periodo, p.punt_idbodega, p.punt_centro_op, p.punt_nit, p.punt_sucursal, p.punt_bodegapv";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, fecha);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    

    public List datosKits(String fecha) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "select p.prod_codigo, p.prod_referencia, p.prod_nombre, sum(d.fade_cantidad) cantidad " +
                "from mdm_productos p, mdm_factura_detalle d, mdm_factura f " +
                "where f.fact_codigo = d.fade_fact_codigo " +
                "and p.prod_codigo = d.fade_prod_codigo and prod_clpr_codigo <> 16 " +
                "and exists (select 'x' from mdm_ingredientes i where i.ingr_prod_codigo = p.prod_codigo) " +
                "and f.fact_periodo = ? " +
                "group by p.prod_codigo, p.prod_referencia, p.prod_nombre";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, fecha);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    

    public List<MdmPuntos> getPuntosMigrados() {
        List<MdmPuntos> puntos = new ArrayList<>();
        try {
            String queryName = "SELECT p.* FROM mdm_puntos_migrados m, mdm_puntos p where p.punt_codigo = m.pumi_punt_codigo and p.punt_esta_codigo = 0";
            javax.persistence.Query query = em.createNativeQuery(queryName, MdmPuntos.class);
            puntos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return puntos;
    }
    
    public List<MdmPuntos> getPuntosMigradosByRuta(int ruta) {
        List<MdmPuntos> puntos = new ArrayList<>();
        try {
            String queryName = "SELECT p.* FROM mdm_puntos p where p.punt_ruta_codigo = ? and p.punt_esta_codigo = 0";
            javax.persistence.Query query = em.createNativeQuery(queryName, MdmPuntos.class);
            query.setParameter(1, ruta);
            puntos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return puntos;
    }

    public List<MdmPuntos> getPuntosMigradosByPunto(String punto) {
        List<MdmPuntos> puntos = new ArrayList<>();
        try {
            String queryName = "SELECT p.* FROM mdm_puntos_migrados m, mdm_puntos p where p.punt_codigo = m.pumi_punt_codigo and p.punt_codigo in (" + punto + ") and p.punt_esta_codigo = 0";
            javax.persistence.Query query = em.createNativeQuery(queryName, MdmPuntos.class);
            query.setParameter(1, punto);
            puntos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return puntos;
    }
    
    public MdmPuntos getPunto(int codPunto) {
        List<MdmPuntos> puntos = new ArrayList<>();
        MdmPuntos punto = null;
        try {
            String queryName = "SELECT p.* FROM mdm_puntos p where p.punt_codigo = ?";
            javax.persistence.Query query = em.createNativeQuery(queryName, MdmPuntos.class);
            query.setParameter(1, codPunto);
            puntos = query.getResultList();
            if (puntos.size()>0){
                punto = puntos.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return punto;
    }

    public List getActualizacionesPendientes() {
        List registros = new ArrayList<>();
        try {
            String queryName = "select r.reac_codigo, r.reac_fecha_actualizar \n" +
                "from mdm_registro_actualizaciones r\n" +
                ", mdm_registro_actualizaciones_detalle rd\n" +
                "where r.reac_codigo = rd.rade_reac_codigo\n" +
                "and r.reac_fecha_actualizar <= now()\n" +
                "and rd.rade_estado = 'P'\n" +
                "and rd.rade_cantidad_reintentos <= 120\n" +
                "GROUP BY r.reac_codigo, r.reac_fecha_actualizar";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            registros = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return registros;
    }

    public List getActualizacionesDetallePendientes(int codigo) {
        List registros = new ArrayList<>();
        try {
            String queryName = "select r.reac_codigo, p.punt_codigo, p.punt_ruta_codigo, p.punt_nombrehost, p.punt_ipvpn, rd.rade_codigo, rd.rade_estado, rd.rade_cantidad_reintentos, rd.rade_opcion " +
                "from mdm_registro_actualizaciones r\n" +
                ", mdm_registro_actualizaciones_detalle rd\n" +
                ", mdm_puntos p\n" +
                "where r.reac_codigo = rd.rade_reac_codigo\n" +
                "and r.reac_fecha_actualizar <= now()\n" +
                "and rd.rade_estado = 'P'\n" +
                "and rd.rade_cantidad_reintentos <= 120\n" +
                "and p.punt_codigo = rd.rade_punt_codigo and r.reac_codigo = ?";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, codigo);
            registros = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return registros;
    }

    public List datosVenta(String fecha, String obsequio) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "select a.prod_codigo " +
                ", periodo " +
                ", p2.prod_referencia " +
                ", p2.prod_nombre " +
                ", p2.prod_clpr_codigo " +
                ", sum(cantidad) cantidad  " +
                ", sum(valor_facturado) valor_facturado " +
                ", ifnull(sum(valor_descuento),0) valor_descuento " +
                ", round(sum(base_imp),0) base_impuesto " +
                ", round(sum(imp),0)  impuesto " +
                ", fade_impu_codigo, fade_impu_valor, impu_codigo_unoee, clpr_unidad_empaque " +
                "from( " +
                "select fade_fact_codigo " +
                ", date_format(f.fact_periodo, '%Y%m%d') periodo " +
                ", p.prod_codigo " +
                ", p.prod_referencia " +
                ", p.prod_nombre " +
                ", p.prod_clpr_codigo " +
                ", d.fade_en_combo " +
                ", d.fade_cantidad cantidad " +
                ", (d.fade_valor_unitario_facturado * d.fade_cantidad) valor_facturado " +
                ", (d.fade_valor_descuento) valor_descuento " +
                ", (d.fade_valor_base_impuesto) base_imp " +
                ", (d.fade_valor_impuesto) imp, fade_impu_codigo, d.fade_impu_valor, i.impu_codigo_unoee, c.clpr_unidad_empaque " +
                "from mdm_productos p, mdm_factura_detalle d, mdm_factura f, mdm_clase_producto c, mdm_impuestos i  " +
                "where f.fact_codigo = d.fade_fact_codigo  " +
                "and p.prod_codigo = d.fade_prod_codigo " +
                "and p.prod_clpr_codigo = c.clpr_codigo " +
                "and p.prod_impu_codigo = i.impu_codigo " +
                "and d.fade_es_obsequio = ? " +
                "and f.fact_periodo = ? " +
                ") a, mdm_productos p2 " +
                "where a.prod_codigo = p2.prod_codigo " +
                "group by a.prod_codigo, p2.prod_referencia, p2.prod_nombre, p2.prod_clpr_codigo, fade_impu_codigo, fade_impu_valor, impu_codigo_unoee, clpr_unidad_empaque ";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, obsequio);
            query.setParameter(2, fecha);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    


    public List datosSPP(int punto, String fechaIni, String fechaFin) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "SELECT * \n" +
                "FROM mdm_movimientos_productos m\n" +
                "WHERE m.mopr_timo_codigo = 5\n" +
                "AND m.mopr_esta_codigo = 0\n" +
                "AND m.mopr_periodo >= ?\n" +
                "AND m.mopr_periodo <= ? \n";
            if (punto == -1){
               queryName = queryName + " AND m.mopr_punt_codigo = ?";
            }
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, fechaIni);
            query.setParameter(2, fechaFin);
            if (punto == -1){
                query.setParameter(3, punto);
            }
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    
    
    public List datosDetalleSPP(int codMov) {
        List datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "SELECT p.prod_codigo, p.prod_referencia, d.mpde_cantidad \n" +
                "FROM mdm_movimientos_productos m\n" +
                ", mdm_movimientos_productos_detalle d\n" +
                ", mdm_productos p\n" +
                "WHERE m.mopr_codigo = d.mpde_mopr_codigo\n" +
                "AND d.mpde_prod_codigo = p.prod_codigo\n" +
                "AND m.mopr_timo_codigo = 5\n" +
                "AND m.mopr_esta_codigo = 0\n" +
                "AND m.mopr_codigo = ?";
            javax.persistence.Query query = em.createNativeQuery(queryName);
            query.setParameter(1, codMov);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    

    public List<MdProgramacionFinal> obtenerProgramacionesProductosPendientes(String fechaIni, String fechaFin) {
        List<MdProgramacionFinal> datos = new ArrayList<>();
        try {
            String queryName = "";
            queryName = "SELECT p.* FROM md_programacion_final p\n" +
                "WHERE p.prog_fecha_despacho >= ?\n" +
                "AND p.prog_fecha_despacho <= ?\n" +
                "AND p.prog_recibido = 'N'";
            javax.persistence.Query query = em.createNativeQuery(queryName, MdProgramacionFinal.class);
            query.setParameter(1, fechaIni);
            query.setParameter(1, fechaFin);
            datos = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
           // System.out.println("ERROR DATOS: " + detalle);
        }
        return datos;
    }    
    
}
