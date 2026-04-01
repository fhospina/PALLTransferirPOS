/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.modelo.MdmConfig;
import co.com.mdmpall.modelo.MdmPuntos;
import com.github.fracpete.processoutput4j.output.CollectingProcessOutput;
import com.github.fracpete.rsync4j.RSync;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 *
 * @author fhospina
 */
public class EnviarArchivosAPOSBatch {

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
        final File folder = new File(config.getConfUrlMdm());
        String files;
        int error = 0;
        int errorInd = 0;
        try {
            File f = null;//File.createTempFile("prefix-", ".xml");
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            // List<MdmPuntos> puntos = puntosFacade.findNativeAll();
            List<MdmPuntos> migrados = puntosFacade.getPuntosMigrados();
            File[] listOfFiles = folder.listFiles();
            for (MdmPuntos punto : migrados) {
              //  System.out.println("entro " + punto.getPuntNombre());
                // f = new File(listOfFiles[i].getName());
                try {
                    Scp session = new Scp(punto.getPuntNombrehost());
                    session.setHost(punto.getPuntIpvpn());
                    session.setUsername("root");
                    if (null == punto.getPuntCodigo()) {
                        session.setPassword("pvs.pall");
                    }else switch (punto.getPuntCodigo()) {
                        case 55:
                            session.setPassword("P411.s4");
                            break;
                        case 86:
                        case 18:
                        case 33:
                        case 135:
                            session.setPassword("P4112019");
                            break;
                        default:
                            session.setPassword("P4112019");
                            break;
                    }
                    //session.setKeyfile("/root/.ssh/id_rsa");
                    session.setTrust(true);
                    session.setVerbose(true);
                    session.setRemoteDirectory(config.getConfUrlMdm());
                    session.setVerbose(true);
                    for (int i = 0; i < listOfFiles.length; i++) {
                        if (listOfFiles[i].isFile()) {
                            errorInd = 0;
                            f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                           // System.out.println(listOfFiles[i].getName());
                            try {
                                if (listOfFiles[i].getName().endsWith("programacion.mdm") || listOfFiles[i].getName().endsWith("pedidoInsumos.mdm") || listOfFiles[i].getName().endsWith("salidaProductosPaP.pos")){
                                    String[] d = listOfFiles[i].getName().split("-");
                                    if (Integer.parseInt(d[0]) == punto.getPuntCodigo().intValue()){
                                     //   System.out.println("entro " + error + " - " + d[0]);
                                        session.uploadFile(f, config.getConfUrlMdm());                                            
                                        String fecha = sdf.format(new Date());
                                        System.out.println(config.getConfUrlMdm() + f.getName());
                                        Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                                        Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                                        Files.move(FROM, TO);//, options);
                                    }
                                }else{
                                 //   System.out.println("entro " + listOfFiles[i].getName());
                                    session.uploadFile(f, config.getConfUrlMdm());
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                error++;
                            }
                            //System.out.println(i);
                        }
                        if (errorInd == 0) {
                        //    System.out.println("fin " + listOfFiles[i].getName());
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            if (error == 0) {
                for (int i = 0; i < listOfFiles.length; i++) {
                    if (listOfFiles[i].isFile()) {
                        f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                       // System.out.println(listOfFiles[i].getName());
                        //System.out.println(i);
                    //    System.out.println("fin " + listOfFiles[i].getName());
                        String fecha = sdf.format(new Date());
                        System.out.println(config.getConfUrlMdm() + f.getName());
                        Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                        Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                        Files.move(FROM, TO);//, options);
                    }
                }
            }
        }catch(Exception e){
        }
    }

    public static void main2(String[] args) throws Exception {
        //java -cp "/opt/procesosMDM/MDM.jar" mdm.MDM_INC
        //System.out.println("co.com.mdmpall.procesos.EnviarArchivosAPOSBatch.main()");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        // Change this to match the environment you want to watch.
        MdmConfigFacade configFacade = new MdmConfigFacade();
        MdmConfig config = configFacade.find(0);
        final File folder = new File(config.getConfUrlMdm());
        String files;
        int error = 0;
        try {
            File f = null;//File.createTempFile("prefix-", ".xml");
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            // List<MdmPuntos> puntos = puntosFacade.findNativeAll();
            List<MdmPuntos> migrados = puntosFacade.getPuntosMigrados();
            File[] listOfFiles = folder.listFiles();
            for (int i = 0; i < listOfFiles.length; i++) {
                if (listOfFiles[i].isFile()) {
                    for (MdmPuntos punto : migrados) {
                        f = new File(config.getConfUrlMdm() + listOfFiles[i].getName());
                        // f = new File(listOfFiles[i].getName());
                        try {
                            Scp session = new Scp(punto.getPuntNombrehost());
                            session.setHost(punto.getPuntIpvpn());
                            session.setUsername("root");
                            if (punto.getPuntCodigo() == 55) {
                                System.out.println(f.getName());
                                session.setPassword("P411.s4");
                            } else {
                                session.setPassword("pvs.pall");
                            }
                            //session.setKeyfile("/root/.ssh/id_rsa");
                            session.setTrust(true);
                            session.setVerbose(true);
                            session.setRemoteDirectory(config.getConfUrlMdm());
                            session.setVerbose(true);
                            session.uploadFile(f, config.getConfUrlMdm());
                        } catch (Exception e) {
                            e.printStackTrace();
                            error++;
                        }
                        //System.out.println(i);
                    }
                    if (error == 0) {
                        String fecha = sdf.format(new Date());
                        System.out.println(config.getConfUrlMdm() + f.getName());
                        Path FROM = Paths.get(config.getConfUrlMdm() + f.getName());
                        Path TO = Paths.get(config.getConfUrlMdm() + "/../procesadosMDM/" + f.getName() + "_" + fecha);
                        Files.move(FROM, TO);//, options);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}
