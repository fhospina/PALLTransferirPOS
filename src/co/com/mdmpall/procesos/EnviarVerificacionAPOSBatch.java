/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.modelo.MdmPuntos;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author fhospina
 */
public class EnviarVerificacionAPOSBatch {

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {
        try {
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            int tipo = Integer.parseInt(args[0]);//0=Todos : 1=Ruta : 2=Punto
            String dato = args[1];
            List<MdmPuntos> puntos = null;
            switch(tipo) {
                case 0:
                    puntos = puntosFacade.getPuntosMigrados();
                    break;
                case 1:
                    puntos = puntosFacade.getPuntosMigradosByRuta(Integer.parseInt(args[1]));
                    break;
                case 2:
                    puntos = puntosFacade.getPuntosMigradosByPunto(dato);
                    break;
                default:
                    puntos = puntosFacade.getPuntosMigrados();
                    break;
            }
            System.out.println("datos: " + puntos.size());
            List<EnviarVerificacionVersion> hilos = new ArrayList<>();
            String password = "";
            for (MdmPuntos punto : puntos) {
                if (null == punto.getPuntCodigo()) {
                } else {
                    switch (punto.getPuntCodigo()) {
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
                String comando = "sshpass -p " + password + " ssh root@" + punto.getPuntIpvpn() + " awk \"NR==58\" /opt/glassfish4/glassfish/domains/domain1/applications/seos/index.xhtml";
                //System.out.println(comando);
                try {
                    Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                    int exitVal = -1;
                    boolean wexitVal = cpyFileLocal.waitFor(20, TimeUnit.SECONDS);
                    if (!wexitVal) {
                        System.out.println("timeout");
                        cpyFileLocal.destroy();
                    }
                    BufferedReader inStream = new BufferedReader(
                                new InputStreamReader(cpyFileLocal.getInputStream()));
                    /*String version = "";
                    if (inStream.readLine()!=null){
                        version = "Verson: " + inStream.readLine().trim();                        
                    }*/
                    System.out.println(punto.getPuntNombre() + " : " + inStream.readLine().trim().substring(22,30));
                    /*InputStream stderr = cpyFileLocal.getErrorStream();
                    InputStreamReader isr = new InputStreamReader(stderr);
                    BufferedReader br = new BufferedReader(isr);
                    String line = null;
                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }*/
                    exitVal = cpyFileLocal.exitValue();
                    //System.out.println("VALOR: " + exitVal + " : " + wexitVal);
                    if (exitVal > 0) {
                        //System.out.println("Error verificacion: " + punto.getPuntNombre());
                    } else {
                        //System.out.println("Verificacion completa: " + punto.getPuntNombre());
                    }
                } catch (Exception e) {
                    System.out.println(punto.getPuntNombre() + " : " + e.getMessage());
                }
            }
            /*boolean procesando = true;
            //Thread.sleep(100);
            while (procesando) {
                for (EnviarActualizacionBD hilo : hilos) {
                    if (!hilo.isAlive()) {
                        procesando = false;
                    }
                }
            }*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
