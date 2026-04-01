/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

import javax.ws.rs.ClientErrorException;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Response;

/**
 * Jersey REST client generated for REST resource:PosKardexProductosFacadeREST
 * [co.com.pospall.modelo.kardexproductos]<br>
 * USAGE:
 * <pre>
 *        WsKardexRemoto client = new WsKardexRemoto();
 *        Object response = client.XXX(...);
 *        // do whatever with response
 *        client.close();
 * </pre>
 *
 * @author Usuario
 */
public class WsKardexRemoto {

    private WebTarget webTarget;
    private Client client;
    private String BASE_URI = "";

    public WsKardexRemoto() {
        client = javax.ws.rs.client.ClientBuilder.newClient();
        //webTarget = client.target(BASE_URI).path("co.com.pospall.modelo.kardexproductos");
    }

    public String getBASE_URI() {
        return BASE_URI;
    }

    public void setBASE_URI(String BASE_URI) {
        this.BASE_URI = BASE_URI;
    }

    public WebTarget getWebTarget() {
        webTarget = client.target(BASE_URI).path("co.com.pospall.modelo.kardexproductos");
        return webTarget;
    }

    public void setWebTarget(WebTarget webTarget) {
        this.webTarget = webTarget;
    }


    public String programaciones() throws ClientErrorException {
        WebTarget resource = getWebTarget();
        resource = resource.path("programaciones");
        String resultado = resource.request(javax.ws.rs.core.MediaType.TEXT_PLAIN).get(String.class);
        return resultado;
    }

    public String extenderVidaUtil(String codKardex, String nuevaFecha, String usuario) throws ClientErrorException {
        WebTarget resource = getWebTarget();
        resource = resource.path(java.text.MessageFormat.format("{0}/{1}/{2}", new Object[]{codKardex, nuevaFecha, usuario}));
        return resource.request(javax.ws.rs.core.MediaType.TEXT_PLAIN).get(String.class);
    }

    public String eliminarDespacho(int codProgramacion, String usuario) throws ClientErrorException {
        WebTarget resource = getWebTarget();
        resource = resource.path(java.text.MessageFormat.format("eliminarDespacho/{0}/{1}", new Object[]{String.valueOf(codProgramacion), usuario}));
        return resource.request(javax.ws.rs.core.MediaType.TEXT_PLAIN).get(String.class);
    }

    public String registrarProgramacion(String requestEntity, String punto){
        //ObjectMapper mapper = new ObjectMapper();
        WebTarget resource = getWebTarget();
        String resultado = "";
        try{
            resource = resource.path("registrarProgramacion/add");
            //System.out.println("ENTRO :" + punto + " : " + new Date());
            Response response = resource.request(javax.ws.rs.core.MediaType.TEXT_PLAIN).post(javax.ws.rs.client.Entity.entity(requestEntity, javax.ws.rs.core.MediaType.TEXT_PLAIN));
            //response.wait(10);
            resultado = response.getHeaders().getFirst("resultado").toString();
            //System.out.println("SALIO :" + new Date());
        }catch(Exception e){
            resultado = "1";
            //System.out.println("SALIO :" + punto + " : " + new Date());
            //e.printStackTrace();
        }
        return resultado;
    }

    public String registrarProgramacionInsumos(String requestEntity){
        //ObjectMapper mapper = new ObjectMapper();
        WebTarget resource = getWebTarget();
        String resultado = "";
        try{
            resource = resource.path("registrarProgramacionInsumos/add");
            Response response = resource.request(javax.ws.rs.core.MediaType.TEXT_PLAIN).post(javax.ws.rs.client.Entity.entity(requestEntity, javax.ws.rs.core.MediaType.TEXT_PLAIN));
            resultado = response.getHeaders().getFirst("resultado").toString();
        }catch(Exception e){
            resultado = "1";
            e.printStackTrace();
        }
        return resultado;
    }
    
    public void close() {
        client.close();
    }
    
}
