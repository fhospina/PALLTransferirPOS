/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.modelo.MdmPuntos;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author fhospina
 */
public class EnviarArchivosSEOS {

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {
        try {
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            int tipo = Integer.parseInt(args[0]);//0=Todos : 1=Ruta : 2=Punto
            String dato = args[1];
            String origen = args[2];
            String destino = args[3];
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
            System.out.println("datos: " + puntos.size() + " : " +origen + " :" + destino);
            List<EnviarActualizacionArchivosSEOS> hilos = new ArrayList<>();
            for (MdmPuntos punto : puntos) {
                try {
                    //   if (punto.getPuntCodigo()==13 || punto.getPuntCodigo()==14 || punto.getPuntCodigo()==15 || punto.getPuntCodigo()==16){
                    System.out.println("Enviando: " + punto.getPuntCodigo());
                    EnviarActualizacionArchivosSEOS enviar = new EnviarActualizacionArchivosSEOS();
                    enviar.setName(punto.getPuntNombre());
                    enviar.setCodRegistro(Integer.parseInt("0"));
                    enviar.setListado("");
                    enviar.setCodigo(String.valueOf(punto.getPuntCodigo()));
                    enviar.setIpvpn(punto.getPuntIpvpn());
                    enviar.setRutaOrigen(origen);
                    enviar.setRutaDestino(destino);
                    enviar.start();
                    hilos.add(enviar);
                    //    }
                } catch (Exception e) {
                    System.out.println("error hilo" + e.getMessage());
                }
            }
            boolean procesando = true;
            //Thread.sleep(100);
            while (procesando) {
                for (EnviarActualizacionArchivosSEOS hilo : hilos) {
                    if (!hilo.isAlive()) {
                        procesando = false;
                    }
                }
            }
        } catch (Exception e) {
            //e.printStackTrace();
        }
    }
}
