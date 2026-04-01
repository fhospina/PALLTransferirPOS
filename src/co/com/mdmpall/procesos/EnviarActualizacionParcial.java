/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.control.MdmRegistroActualizacionesDetalleFacade;
import co.com.mdmpall.modelo.MdmConfig;
import co.com.mdmpall.modelo.MdmRegistroActualizacionesDetalle;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author Usuario
 */
public class EnviarActualizacionParcial extends Thread {

    private String nombre;
    private long initialTime;
    private String codigo;
    private String listado;
    private String ipvpn;
    private int codRegistro;

    @Override
    public void run() {
        try {
            //System.out.println("datos");
            String password = "";
            System.out.println(codRegistro + " - " + codigo + ": " + nombre);
            if (null == codigo) {
            } else {
                switch (Integer.parseInt(codigo)) {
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
            String comando = "sshpass -p " + password + " rsync -W /opt/seos_release/actualizadorParcial.sh root@" + ipvpn + ":/opt/.";
            System.out.println(comando);
            try {
                Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                int exitVal = -1;
                boolean wexitVal = cpyFileLocal.waitFor(120, TimeUnit.SECONDS);
                if (!wexitVal) {
                    System.out.println("timeout envio: " +  nombre);
                    cpyFileLocal.destroy();
                }
                InputStream stderr = cpyFileLocal.getErrorStream();
                InputStreamReader isr = new InputStreamReader(stderr);
                BufferedReader br = new BufferedReader(isr);
                String line = null;
                while ((line = br.readLine()) != null) {
                 //   System.out.println(line);
                }
                exitVal = cpyFileLocal.exitValue();
                //System.out.println(nombre + " VALOR: " + exitVal + " : " + wexitVal);
                if (exitVal > 0) {
                    System.out.println("Error envio: " + codigo + " : " + nombre);
                } else {
                    String comandoEjecutar = "sshpass -p " + password + " ssh root@" + ipvpn + " sh /opt/actualizadorParcial.sh >> actualizacion.log";
                    System.out.println(nombre + " : " + comandoEjecutar);
                    try {
                        Process ejecutar = Runtime.getRuntime().exec(comandoEjecutar);
                        int exitValE = -1;
                        boolean wexitValE = ejecutar.waitFor(120, TimeUnit.SECONDS);
                        if (!wexitValE) {
                            System.out.println("timeout ejeucion " + nombre);
                            ejecutar.destroy();
                        }
                        InputStream stderrE = ejecutar.getErrorStream();
                        InputStreamReader isrE = new InputStreamReader(stderrE);
                        BufferedReader brE = new BufferedReader(isrE);
                        String lineE = null;
                        while ((lineE = brE.readLine()) != null) {
                            System.out.println(lineE);
                        }
                        exitValE = ejecutar.exitValue();
                        //System.out.println(nombre + " VALOR: " + exitVal + " : " + wexitVal);
                        if (exitValE > 0) {
                            System.out.println("Ejecucion " + codigo + " : " + nombre + " incompleta...");
                        } else {
                            System.out.println("Ejecucion " + codigo + " : " + nombre + " completa...");
                        }
                        System.out.println("Envio completo... : " + nombre);
                    } catch (Exception eE) {
                        System.out.println("ERROR EJECUCION: " + nombre + " : " + eE.getMessage());
                    }
                }
            } catch (Exception e) {
                System.out.println("OTRO ERROR: "+ nombre + " : " + e.getMessage());
            }
        }catch(Exception g){
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getInitialTime() {
        return initialTime;
    }

    public void setInitialTime(long initialTime) {
        this.initialTime = initialTime;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getListado() {
        return listado;
    }

    public void setListado(String listado) {
        this.listado = listado;
    }

    public String getIpvpn() {
        return ipvpn;
    }

    public void setIpvpn(String ipvpn) {
        this.ipvpn = ipvpn;
    }

    public int getCodRegistro() {
        return codRegistro;
    }

    public void setCodRegistro(int codRegistro) {
        this.codRegistro = codRegistro;
    }

}
