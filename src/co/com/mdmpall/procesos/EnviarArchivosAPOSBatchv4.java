/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.CargarDespachosInd;
import co.com.mdmpall.control.MdProgramacionFinalFacade;
import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.control.MdmRegistroActualizacionesDetalleFacade;
import co.com.mdmpall.modelo.MdmConfig;
import co.com.mdmpall.modelo.MdmPuntos;
import co.com.mdmpall.modelo.MdmRegistroActualizacionesDetalle;
import co.com.pall.modelo.MdProgramacionFinal;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author fhospina
 */
public class EnviarArchivosAPOSBatchv4 {

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {
        //java -cp "/opt/procesosMDM/MDM.jar" mdm.MDM_INC
        //System.out.println("co.com.mdmpall.procesos.EnviarArchivosAPOSBatch.main()");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        // Change this to match the environment you want to watch.
        MdmConfigFacade configFacade = new MdmConfigFacade();
        MdmConfig config = configFacade.find(0);
        MdProgramacionFinalFacade progFacade = new MdProgramacionFinalFacade();
        int error = 0;
        int errorInd = 0;
        String fechaIni = args[0];
        String fechaFin = args[1];
        try {
            File f = null;//File.createTempFile("prefix-", ".xml");
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            // List<MdmPuntos> puntos = puntosFacade.findNativeAll();

            List<MdProgramacionFinal> programaciones = puntosFacade.obtenerProgramacionesProductosPendientes(fechaIni, fechaFin);
            List<CargarDespachosInd> hilos = new ArrayList<>();
            error = 0;
            for (MdProgramacionFinal prog :  programaciones) {
                try{
                    String listado = "";
                    CargarDespachosInd enviar = new CargarDespachosInd();
                    enviar.setName(prog.getProgPuntCodigo().getPuntNombre());
                    enviar.setProgFinal(prog);
                    enviar.setIpvpn(prog.getProgPuntCodigo().getPuntIpvpn());
                    enviar.start();
                    hilos.add(enviar);
                }catch(Exception e){
                 //   System.out.println("error hilo: " + registro[0].toString() + " : " + e.getMessage());
                }
                boolean procesando = true;
                //Thread.sleep(100);
                while (procesando) {              
                    if (hilos.size()>0){
                        for (CargarDespachosInd hilo : hilos) {
                            if (!hilo.isAlive()){
                                procesando = false;
                            }
                        }                   
                    }else{
                        procesando = false;
                    }
                }
                error = 0;
                /*for (Object detalleRegistro : detalleRegistros) {
                    Object[] detalle = (Object[]) detalleRegistro;
                    MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(Integer.parseInt(detalle[5].toString()));
                //    System.out.println("BOORAR " + Integer.parseInt(detalle[5].toString())+" - "+ regDetalle.getRadeEstado());
                    if (regDetalle.getRadeEstado().equals("P")){
                        error++;
                    }
                }       */     
                // System.out.println("BOORAR " + error);
            }
        } catch (Exception e) {
        //    e.printStackTrace();
        }
    }
}
