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
import com.github.fracpete.processoutput4j.output.CollectingProcessOutput;
import com.github.fracpete.rsync4j.RSync;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 *
 * @author fhospina
 */
public class EnviarArchivosAPOSBatchv2 {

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
            for (int i = 0; i < listOfFiles.length; i++) {
                if (listOfFiles[i].isFile()) {
                    errorInd = 0;
                    f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                    // System.out.println(listOfFiles[i].getName());
                    try {
                        if (listOfFiles[i].getName().endsWith("programacion.mdm") || listOfFiles[i].getName().endsWith("pedidoInsumos.mdm") || listOfFiles[i].getName().endsWith("salidaProductosPaP.pos") || listOfFiles[i].getName().endsWith("pptoPunto.mdm")) {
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
                                String comando = "sshpass -p " + password + " rsync " + config.getConfUrlMdm() + listOfFiles[i].getName() + " root@" + punto.getPuntIpvpn() + ":" + config.getConfUrlMdm() + ".";
                                try{
                                    Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                                    boolean wexitVal = cpyFileLocal.waitFor(20, TimeUnit.SECONDS);
                                    if (!wexitVal) {
                                        System.out.println("timeout");
                                        cpyFileLocal.destroy();
                                    }
                                    InputStream stderr = cpyFileLocal.getErrorStream();
                                    InputStreamReader isr = new InputStreamReader(stderr);
                                    BufferedReader br = new BufferedReader(isr);
                                    String line = null;
                                    while ((line = br.readLine()) != null) {
                                        System.out.println(line);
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
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("OTRO ERROR: " + e.getMessage());
                        error++;
                    }
                    //System.out.println(i);
                }
            }
            List registros = puntosFacade.getActualizacionesPendientes();
                        System.out.println("O: " + registros.size());
            for (Object reg : registros) {
                Object[] registro = (Object[]) reg;
                String listado = "";
                List detalleRegistros = puntosFacade.getActualizacionesDetallePendientes(Integer.parseInt(registro[0].toString()));
                for (Object detalleRegistro : detalleRegistros) {
                    Object[] detalle = (Object[]) detalleRegistro;
                    for (File listOfFile : listOfFiles) {
                        if (listOfFile.getName().startsWith(detalle[0].toString())) {
                            listado = listado + " " + listOfFile.getName();
                        }
                    }
                    try {
                        String password = "";
                        if (null == detalle[1]) {
                        } else {
                            switch (Integer.parseInt(detalle[1].toString())) {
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
                        errorInd = 0;
                        String comando = "sshpass -p " + password + " rsync " + config.getConfUrlMdm() + listado.trim() + " root@" + detalle[4].toString() + ":" + config.getConfUrlMdm() + ".";
                        System.out.println(comando);
                        try {
                            Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                            int exitVal = -1;
                            /*Worker worker = new Worker(cpyFileLocal);
                            worker.start();
                            try {
                                worker.join(2);
                                if (worker.exit != null) {
                                    exitVal = worker.exit;
                                } else {
                                    throw new TimeoutException();
                                }
                            } catch (InterruptedException ex) {
                                worker.interrupt();
                                Thread.currentThread().interrupt();
                                throw ex;
                            //} finally {
                            //    cpyFileLocal.destroyForcibly();
                            }*/
                            boolean wexitVal = cpyFileLocal.waitFor(20, TimeUnit.SECONDS);
                            if (!wexitVal) {
                                System.out.println("timeout");
                                MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(Integer.parseInt(detalle[5].toString()));
                                regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                                registroDetalleFacade.edit(regDetalle);
                                cpyFileLocal.destroy();
                            }
                            InputStream stderr = cpyFileLocal.getErrorStream();
                            InputStreamReader isr = new InputStreamReader(stderr);
                            BufferedReader br = new BufferedReader(isr);
                            String line = null;
                            while ((line = br.readLine()) != null) {
                                System.out.println(line);
                            }
                            exitVal = cpyFileLocal.exitValue();
                            //System.out.println("VALOR: " + exitVal + " : " + wexitVal);
                            MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(Integer.parseInt(detalle[5].toString()));
                            if (exitVal > 0) {
                                regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                                error++;
                            } else {
                                regDetalle.setRadeEstado("T");
                                regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                                System.out.println("Envio completo...");
                            }
                            registroDetalleFacade.edit(regDetalle);
                        } catch (Exception e) {
                            System.out.println("ERROR: " + e.getMessage());
                            error++;
                        }
                    } catch (Exception e) {
                        System.out.println("OTRO ERROR: " +  e.getMessage());
                    }
                }
                if (error == 0) {
                    for (int i = 0; i < listOfFiles.length; i++) {
                        if (listOfFiles[i].isFile()) {
                            f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                            if (f.getName().startsWith(registro[0].toString())) {
                                String fecha = sdf.format(new Date());
                                System.out.println(config.getConfUrlMdm() + f.getName());
                                Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                                Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                                Files.move(FROM, TO);//, options);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static class Worker extends Thread {

        private final Process process;
        private Integer exit;

        private Worker(Process process) {
            this.process = process;
        }

        public void run() {
            try {
                exit = process.waitFor();
            } catch (InterruptedException ignore) {
                return;
            }
        }
    }
}
