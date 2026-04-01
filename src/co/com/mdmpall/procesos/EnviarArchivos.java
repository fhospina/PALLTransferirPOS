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
public class EnviarArchivos extends Thread {

    private String nombre;
    private long initialTime;
    private String codigo;
    private String listado;
    private int error = 0;
    private int errorInd = 0;
    private String ipvpn;
    private int codRegistro;
    private final MdmConfigFacade configFacade = new MdmConfigFacade();
    private final MdmRegistroActualizacionesDetalleFacade registroDetalleFacade = new MdmRegistroActualizacionesDetalleFacade();
    private final MdmConfig config = configFacade.find(0);

    @Override
    public void run() {
        try {
            String password = "";
            //System.out.println(codRegistro + " - " + codigo);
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
            errorInd = 0;
            String comando = "sshpass -p " + password + " rsync " + config.getConfUrlMdm() + listado.trim() + " root@" + ipvpn + ":" + config.getConfUrlMdm() + ".";
            System.out.println(comando);
            try {
                MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(codRegistro);
                if (ipvpn != null && !listado.isEmpty()) {
                    Process cpyFileLocal = Runtime.getRuntime().exec(comando);
                    int exitVal = -1;
                    boolean wexitVal = cpyFileLocal.waitFor(180, TimeUnit.SECONDS);
                    if (!wexitVal) {
                        System.out.println("timeout");
                        //MdmRegistroActualizacionesDetalle regDetalle = registroDetalleFacade.find(codRegistro);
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
                    if (exitVal > 0) {
                        regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                        error++;
                        System.out.println("Error completo: " + regDetalle.getRadePuntCodigo() + " : " + error);
                    } else {
                        regDetalle.setRadeEstado("T");
                        regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                        System.out.println("Envio completo: " + regDetalle.getRadePuntCodigo());
                    }
                } else {
                    regDetalle.setRadeEstado("T");
                    regDetalle.setRadeCantidadReintentos(regDetalle.getRadeCantidadReintentos() + 1);
                    System.out.println("No Enviado sin ip: " + regDetalle.getRadeCodigo() + " : " + regDetalle.getRadePuntCodigo());
                }
                registroDetalleFacade.edit(regDetalle);
                //System.out.println("actualizado " + regDetalle.getRadeCodigo());
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage()  + " : " + ipvpn);
                error++;
            }
        } catch (Exception e) {
            System.out.println("OTRO ERROR: " + e.getMessage() + " : " + ipvpn);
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

    public int getError() {
        return error;
    }

    public void setError(int error) {
        this.error = error;
    }

    public int getErrorInd() {
        return errorInd;
    }

    public void setErrorInd(int errorInd) {
        this.errorInd = errorInd;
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
