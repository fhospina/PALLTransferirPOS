/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.control;

import co.com.pall.modelo.MdProgramacionFinal;
import com.fasterxml.jackson.databind.ObjectMapper;
import services.WsKardexRemoto;

/**
 *
 * @author Usuario
 */
public class CargarDespachosInd extends Thread {

    private int error = 0;
    private MdProgramacionFinal progFinal;
    private String rutaMDM;
    private String ipvpn;
    private String puntoNombre;
    private MdProgramacionFinalFacade progFacade;
            
    @Override
    public void run() {
        try {
            WsKardexRemoto wsKardexRemoto = new WsKardexRemoto();
            wsKardexRemoto.setBASE_URI("http://" + ipvpn + ":8080/seos/webresources");
            ObjectMapper mapper = new ObjectMapper();
            String inv = mapper.writeValueAsString(progFinal);
            //System.out.println("hilp prog 0 " + inv);
            String resultadoInv = wsKardexRemoto.registrarProgramacion(inv, puntoNombre);
            //System.out.println("hilp prog " + resultadoInv);
            if (resultadoInv.equals("0") || resultadoInv.isEmpty()){
                progFinal.setProgEstado(3);
                progFacade.edit(progFinal);
                //System.out.println("hilp 2");
                //String rutaP = rutaMDM;
                //System.out.println("hilp 3");
                //System.out.println(rutaP + progFinal.getProgPuntCodigo().getPuntCodigo() + "-" + progFinal.getProgNumeroDespacho() + "-programacion.mdm");
                //mapper.writerWithDefaultPrettyPrinter().writeValue(new File(rutaP + progFinal.getProgPuntCodigo().getPuntCodigo() + "-" + progFinal.getProgNumeroDespacho() + "-programacion.mdm"), progFinal);
            }
        } catch (Exception e) {
            System.out.println(puntoNombre + " : " + e.getMessage());
            //e.printStackTrace();
        }
    }

    public MdProgramacionFinal getProgFinal() {
        return progFinal;
    }

    public void setProgFinal(MdProgramacionFinal progFinal) {
        this.progFinal = progFinal;
    }

    public String getIpvpn() {
        return ipvpn;
    }

    public void setIpvpn(String ipvpn) {
        this.ipvpn = ipvpn;
    }

    public String getPuntoNombre() {
        return puntoNombre;
    }

    public void setPuntoNombre(String puntoNombre) {
        this.puntoNombre = puntoNombre;
    }


    public String getRutaMDM() {
        return rutaMDM;
    }

    public void setRutaMDM(String rutaMDM) {
        this.rutaMDM = rutaMDM;
    }

    public MdProgramacionFinalFacade getProgFacade() {
        return progFacade;
    }

    public void setProgFacade(MdProgramacionFinalFacade progFacade) {
        this.progFacade = progFacade;
    }
    
}
