/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.control.MdmRegistroActualizacionesDetalleFacade;
import co.com.mdmpall.modelo.MdmConfig;
import co.com.mdmpall.modelo.MdmPuntos;
import co.com.mdmpall.modelo.MdmRegistroActualizacionesDetalle;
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
public class EnviarArchivosAPOSBatchv3 {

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
        MdmRegistroActualizacionesDetalleFacade registroDetalleFacade = new MdmRegistroActualizacionesDetalleFacade();
        MdmConfig config = configFacade.find(0);
        final File folder = new File(config.getConfUrlMdm());
        String files;
        int error = 0;
        int errorInd = 0;
        try {
            File f = null;//File.createTempFile("prefix-", ".xml");
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            // List<MdmPuntos> puntos = puntosFacade.findNativeAll();
            File[] listOfFiles = folder.listFiles();
            List<EnviarArchivosProg> hilosProg = new ArrayList<>();
            for (int i = 0; i < listOfFiles.length; i++) {
                if (listOfFiles[i].isFile()) {
                    errorInd = 0;
                    f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                    // System.out.println(listOfFiles[i].getName());
                    try {
                        if (listOfFiles[i].getName().endsWith("programacion.mdm") || listOfFiles[i].getName().endsWith("programacionInsumos.mdm") || listOfFiles[i].getName().endsWith("salidaProductosPaP.pos") || listOfFiles[i].getName().endsWith("pptoPunto.mdm") || listOfFiles[i].getName().endsWith("pptoCombosPunto.mdm")) {
                            System.out.println(listOfFiles[i].getName());
                            String[] d = listOfFiles[i].getName().split("-");
                            MdmPuntos punto = puntosFacade.find(Short.parseShort(d[0]));
                            if (Integer.parseInt(d[0]) == punto.getPuntCodigo().intValue()) {
                                String password = "";
                                if (null == punto.getPuntCodigo()) {
                                } else {
                                    switch (punto.getPuntCodigo().intValue()) {
                                        case 0:
                                            password = "locurasa";
                                            break;
                                        case 55:
                                            password = "P411.s4";
                                            break;
                                        case 86:
                                        case 18:
                                        case 33:
                                        case 135:
                                            password = "P4112019";
                                            break;
                                        default:
                                            password = "P4112019";
                                            break;
                                    }
                                }
                                EnviarArchivosProg enviar = new EnviarArchivosProg();
                                enviar.setName(listOfFiles[i].getName());
                                enviar.setCodRegistro(i);
                                enviar.setListado(listOfFiles[i].getName());
                                enviar.setCodigo(punto.getPuntCodigo().toString());
                                String ip = punto.getPuntIpvpn();
                                enviar.setIpvpn(ip);
                                enviar.start();
                                hilosProg.add(enviar);
                            }
                        }
                        /*boolean procesando = true;
                        //Thread.sleep(100);
                        while (procesando) {              
                            if (hilosProg.size()>0){
                                for (EnviarArchivosProg hilo : hilosProg) {
                                    if (!hilo.isAlive()){
                                        procesando = false;
                                    }
                                }                   
                            }else{
                                procesando = false;
                            }
                        }*/

                                /*String comando = "sshpass -p " + password + " rsync " + config.getConfUrlMdm() + listOfFiles[i].getName() + " root@" + punto.getPuntIpvpn() + ":" + config.getConfUrlMdm() + ".";
                                try{
                                    Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                                    boolean wexitVal = cpyFileLocal.waitFor(20, TimeUnit.SECONDS);
                                    if (!wexitVal) {
                                        System.out.println("timeout");
                                        cpyFileLocal.destroy();
                                    }
                                    int exitVal = cpyFileLocal.exitValue();
                                    if (exitVal > 0) {
                                        error++;
                                    } else {
                                        String fecha = sdf.format(new Date());
                                        System.out.println(config.getConfUrlMdm() + f.getName());
                                        Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                                        Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                                        Files.move(FROM, TO);//, options);
                                    }
                                }catch(Exception g){
                                    System.out.println("ERROR: " + g.getMessage());
                                    error++;
                                }*/
                    } catch (Exception e) {
                        System.out.println("OTRO ERROR: " + e.getMessage());
                        error++;
                    }
                    //System.out.println(i);
                }
            }
            List registros = puntosFacade.getActualizacionesPendientes();
            List<EnviarArchivos> hilos = new ArrayList<>();
            error = 0;
            for (Object reg : registros) {
                Object[] registro = (Object[]) reg;
                List detalleRegistros = puntosFacade.getActualizacionesDetallePendientes(Integer.parseInt(registro[0].toString()));
                for (Object detalleRegistro : detalleRegistros) {
                    try{
                        String listado = "";
                        Object[] detalle = (Object[]) detalleRegistro;
                        for (File listOfFile : listOfFiles) {
                            if (listOfFile.getName().startsWith(detalle[0].toString())) {
                                listado = listado + " " + listOfFile.getName();
                            }
                        }
                        EnviarArchivos enviar = new EnviarArchivos();
                        enviar.setName(detalle[5].toString());
                        enviar.setCodRegistro(Integer.parseInt(detalle[5].toString()));
                        enviar.setListado(listado);
                        enviar.setCodigo(detalle[1].toString());
                        String ip = null;
                        if (detalle[4] != null){
                            ip = detalle[4].toString();
                        }
                        enviar.setIpvpn(ip);
                        enviar.start();
                        hilos.add(enviar);
                    }catch(Exception e){
                        System.out.println("error hilo: " + registro[0].toString() + " : " + e.getMessage());
                    }
                }
                boolean procesando = true;
                //Thread.sleep(100);
                while (procesando) {              
                    if (hilos.size()>0){
                        for (EnviarArchivos hilo : hilos) {
                            if (!hilo.isAlive()){
                                procesando = false;
                            }
                        }                   
                    }else{
                        procesando = false;
                    }
                }
                error = 0;
                for (Object detalleRegistro : detalleRegistros) {
                    Object[] detalle = (Object[]) detalleRegistro;
                    MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(Integer.parseInt(detalle[5].toString()));
                //    System.out.println("BOORAR " + Integer.parseInt(detalle[5].toString())+" - "+ regDetalle.getRadeEstado());
                    if (regDetalle.getRadeEstado().equals("P")){
                        error++;
                    }
                }            
                // System.out.println("BOORAR " + error);
                if (error == 0) {
                    //System.out.println("BOORAR " + registro[0].toString());
                    for (int i = 0; i < listOfFiles.length; i++) {
                        if (listOfFiles[i].isFile()) {
                            f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                            if (f.getName().startsWith(registro[0].toString())) {
                                String fecha = sdf.format(new Date());
                               // System.out.println(config.getConfUrlMdm() + f.getName());
                                Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                                Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                                Files.move(FROM, TO);//, options);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
        //    e.printStackTrace();
        }
    }
}
