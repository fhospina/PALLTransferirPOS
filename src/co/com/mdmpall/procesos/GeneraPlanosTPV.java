/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.modelo.MdmPuntos;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.util.List;
import javax.faces.context.FacesContext;

/**
 *
 * @author fhospina
 */
public class GeneraPlanosTPV {
    public static void main(String[] args) throws Exception {
        procesarPlano();
    }
    
    public static void procesarPlano() { 
        String respuestaCsv = "";
        FacesContext context = FacesContext.getCurrentInstance();
        FileOutputStream archivo = null;
        PrintStream p = null;
        String cadena = "";
        int secuencia = 1;
        
        try{
            String outFilename = "D:\\proyectos\\pall\\prueba.fvc";
            File file = new File("D:\\proyectos\\pall\\prueba.fvc");  
            if (file.exists()){
                file.delete();
            }
            MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
            //List<MdmPuntos> puntos = puntosFacade.findNativeAll();

            file = null;
            archivo = new FileOutputStream(outFilename, false);
            p = new PrintStream(archivo);
            List datosPunto = puntosFacade.datosPuntos("2018-08-25");
            Object[] datoPunto = null;
            String retorno = "\r\n";

            //encabezado
            cadena = completar("0", 6, "L") + "1" + completar("0", 7, "L") + "1001" + retorno;
            secuencia++;
            p.print(cadena);
            for (Object object : datosPunto) {
                datoPunto = (Object[])object;                
                List consultaNumDoc = puntosFacade.consultaPrimerayUltimaFacturaDiariaPos("2018-08-25");
                Object[] numDoc = null;
                for (Object num : consultaNumDoc) {
                    numDoc = (Object[])num;                
                }
                //respuestaCsv = pmPlanillaController.getSelected().getPlanCodigo().longValue()+ ".siigo";
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(archivo, "ISO-8859-15"));
                p = new PrintStream(archivo);
                String co = datoPunto[3].toString();
                String nit = datoPunto[4].toString();
                String sucursal = datoPunto[5].toString();
                String fecha = datoPunto[1].toString();
                String bodevapv = datoPunto[6].toString();

                String numdoc1 = "123458";
                //45
                cadena = completar("0",7-String.valueOf(secuencia).length(),"L") + secuencia + "04500004001";//1
                cadena =  cadena + "0" + completar(co, 3, "L") + "EKP";
                cadena =  cadena + completar(String.valueOf(numdoc1),8,"L");//2
                cadena =  cadena + fecha + completar("",15,"R") + "07010" + completar("",255,"M") + "610" + completar(bodevapv, 5, "R");//3
                cadena = cadena + "02" + completar("", 153, "R") + "0000000000.0000" + "000000000000000.0000" + "000000000000000.0000";//18 al 29
                cadena = cadena + "000000000000000.0000" + completar("", 255, "R");//30
                cadena =  cadena + retorno;
                secuencia++;
                p.print(cadena);
                
                //kits
                List consultaKits = puntosFacade.datosKits("2018-08-25");
                Object[] datoKit = null;
                int cant_reg = 0;
                cadena = "";
                for (Object kit : consultaKits) {
                    datoKit = (Object[])kit;                
                    String idpkit = datoKit[0].toString();
                    String refkit = datoKit[1].toString();
                    String cantikit = datoKit[3].toString();
                    cant_reg++;
                    
                    //inicio con la informacion del  documento de inventarios 

                    cadena = cadena + completar(String.valueOf(secuencia),7, "L") + "04700007001";//1
                    cadena = cadena + completar(co, 3, "L") + "EKP" + completar(numdoc1,8,"L");
                    cadena = cadena + completar(String.valueOf(cant_reg),10,"L") + completar("", 7, "L"); 
                    cadena = cadena + completar(refkit,50,"R");
                    cadena = cadena + completar("",60,"R") + completar(bodevapv, 5, "L") + completar("",25,"R") + "610" + "01" + "UND ";
                    cadena = cadena + completar(cantikit,15,"L") + ".0000";
                    cadena = cadena + "000000000000000.0000" + "000000000000000.0000" + co + completar("",15,"R");
                    cadena = cadena + "01" + completar("",36,"R") + completar("",2270,"R");
                    cadena = cadena + retorno;
                    p.print(cadena);
                    cadena = "";
                    secuencia++;
                }

                
                cadena = "";

                //inicio archivo informacion documento ventas
                cadena = completar(String.valueOf(secuencia),7,"L") + "04610001001";//1
                cadena = cadena + "0" + "1" + "0" + completar(co, 3, "L") + "FVC";
                cadena = cadena + completar(String.valueOf(numDoc[1]),8,"L");//2
                cadena = cadena + fecha + completar(nit,15,"R") + "522";//3
                cadena = cadena + "1" + "0" + "001" + "001 " + completar(co, 3, "L");//4
                cadena = cadena + completar("",15,"R") + completar(nit,15,"R") + completar(sucursal,3,"L");//5
                cadena = cadena + "890328444" + completar("",28,"R") + "PTOS.VENTA" + "001" + "COPCOP";//6
                cadena =  cadena + "00000001.0000" + "COP" + "00000001.0000" + completar("",2000,"M") + "000";//7
                cadena =  cadena + "1"+ completar("",456,"R")  + completar("",15,"L") + completar("",15,"L") + "." + "0000" +
                        completar("",15,"L") + "." + "0000" + completar("",15,"L") + "." + "0000" +
                        completar("",255,"R") + completar(co, 3, "L") + "0" + completar("",12,"R") + "000";//8
                cadena =  cadena + retorno;
                secuencia++;
                p.print(cadena);

                List consultaVentas = puntosFacade.datosVenta("2018-08-25", "N");
                Object[] datoVenta = null;
                cant_reg = 0;
                cadena = "";
                for (Object venta : consultaVentas) {
                    datoVenta = (Object[])venta;                
                    String idprod = datoVenta[0].toString();
                    String refprod = datoVenta[2].toString();
                    int cantprod = Integer.parseInt(datoVenta[5].toString());
                    String valor = datoVenta[6].toString();
                    String descuento = datoVenta[7].toString();
                    int clase = Integer.parseInt(datoVenta[4].toString());
                    String base = datoVenta[8].toString().substring(0, datoVenta[8].toString().length()-2);
                    String impuesto = datoVenta[9].toString().substring(0, datoVenta[9].toString().length()-2);
                    String tarifa_impuesto = datoVenta[11].toString();
                    String codigo_impuesto = datoVenta[12].toString();
                    String fechaVenta = datoVenta[1].toString();
                    cant_reg++;
                    String valor_neto = String.valueOf(Long.parseLong(valor) - Long.parseLong(impuesto));
                    String und_med2 = datoVenta[13].toString();
                    String und_med = datoVenta[13].toString();
                    /*if(clase==16 || clase==23 || clase==9 ) { 
                        und_med = "VASO";
                        und_med2 = "VASO";
                    }else if(clase==31){ 
                        und_med="PAQ ";
                        und_med2="PAQ ";
                    }*/
                    //inicio con la informacion del  documento de inventarios 

                    cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "04700101001";//1
                    cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                    cadena = cadena + completar(String.valueOf(cant_reg),10,"L") +  completar("", 7, "L") + refprod + completar("", 48 - refprod.length(), "R"); 
                    cadena = cadena + completar("PV" + co,5,"R") + completar("",25,"R") + "501" + "41";
                    cadena = cadena + "0" + completar(co,3,"R") + "01" + "100601" + completar("",9,"R") + completar("",15,"R");
                    cadena = cadena + "001" + completar(und_med,4,"R") + completar(und_med2,4,"R") + completar(String.valueOf(cantprod),15,"L") + ".0000";
                    cadena = cadena +  "000000000000000.0000";
                    cadena = cadena + completar(valor_neto,15,"L") + ".0000" + "2" + "00";
                    cadena = cadena + completar("",2299,"R");                
                    cadena = cadena + retorno;
                    p.print(cadena);
                    cadena = "";
                    secuencia++;

             //inicio descuentos
                    if(Integer.parseInt(descuento)>0)  {
                    //inicio movimiento de descuentos
                        cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "04710001001";//11
                        cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                        cadena = cadena + completar(String.valueOf(cant_reg),10,"L") + "001"; 
                        cadena = cadena + "000.0000" + completar(descuento,15,"L") + ".0000";       
                        cadena = cadena + completar(descuento,15,"L") + ".0000";
                        cadena = cadena + retorno;
                        p.print(cadena);
                        cadena = "";
                        secuencia++;
                    } //fin movimiento descuentos
                    /*String llave_imp = "";
                    switch (Integer.parseInt(tarifa_impuesto)) {
                        case 8:
                            llave_imp="101 ";
                            break;
                        case 16:
                            llave_imp="004 ";
                            break;
                        case 19:
                            llave_imp="023 ";
                            break;
                        default:
                            llave_imp="000 ";
                            break;
                    }*/
                    //inicio movimiento impuestos
                    if(Long.parseLong(impuesto)>0){
                        cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "04720001001";//11
                        cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                        cadena = cadena + completar(String.valueOf(cant_reg),10,"L"); 
                        cadena = cadena + completar(codigo_impuesto, 4, "R") + "100.0000";
                        cadena = cadena + completar(tarifa_impuesto,3,"L") + ".0000";
                        cadena = cadena + completar("0",15,"L") + ".0000" + completar(impuesto,15,"L") + ".0000011    ";       
                        cadena = cadena + "000.0000000.0000000.0000" + completar("0",15,"L") + ".0000";
                        cadena = cadena + retorno;
                        p.print(cadena);
                        cadena = "";
                        secuencia++;
                    }
                }

                List consultaObsequios = puntosFacade.datosVenta("2018-08-25","S");
                //Object[] datoObsequio = null;
                cant_reg = 0;
                cadena = "";
                String motivo = "10";
                for (Object obsequio : consultaObsequios) {
                    datoVenta = (Object[])obsequio;                
                    String idprod = datoVenta[0].toString();
                    String refprod = datoVenta[2].toString();
                    int cantprod = Integer.parseInt(datoVenta[5].toString());
                    String valor = datoVenta[6].toString();
                    String descuento = datoVenta[7].toString();
                    int clase = Integer.parseInt(datoVenta[4].toString());
                    String base = datoVenta[8].toString().substring(0, datoVenta[8].toString().length()-2);
                    String impuesto = datoVenta[9].toString().substring(0, datoVenta[9].toString().length()-2);
                    String tarifa_impuesto = datoVenta[11].toString();
                    String codigo_impuesto = datoVenta[12].toString();
                    String fechaVenta = datoVenta[1].toString();
                    cant_reg++;
                    String und_med2 = datoVenta[13].toString();
                    String und_med = datoVenta[13].toString();
                    /*if(clase==16 || clase==23 || clase==9 ){ 
                        und_med = "VASO";
                        und_med2 = "VASO";
                    }else if(clase==31){ 
                        und_med="PAQ ";
                        und_med2="PAQ ";
                    }*/

                    //inicio con la informacion del  documento de inventarios 

                    cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "04700101001";//1
                    cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                    cadena = cadena + completar(String.valueOf(cant_reg),10,"L") +  completar("", 7, "L") + refprod + completar("", 48 - refprod.length(), "R"); 
                    cadena = cadena + completar("PV" + co,5,"R") + completar("",25,"R") + "501" + motivo;
                    cadena = cadena + "1" + completar(co,3,"R") + "01" + "100601" + completar("",9,"R") + completar("",15,"R");
                    cadena = cadena + "001" + completar(und_med,4,"R") + completar(und_med2,4,"R") + completar(String.valueOf(cantprod),15,"L") + ".0000";
                    cadena = cadena +  "000000000000000.0000";
                    cadena = cadena + completar(valor,15,"L") + ".0000" + "2" + "01";
                    cadena = cadena + completar("",2299,"R");                
                    cadena = cadena + retorno;
                    p.print(cadena);
                    cadena = "";
                    secuencia++;

                    /*String llave_imp = "";
                    switch (Integer.parseInt(tarifa_impuesto)) {
                        case 8:
                            llave_imp="101 ";
                            break;
                        case 16:
                            llave_imp="004 ";
                            break;
                        case 19:
                            llave_imp="023 ";
                            break;
                        default:
                            llave_imp="000 ";
                            break;
                    }*/

                    //inicio movimiento impuestos obsequios
                    if(Long.parseLong(impuesto)>0){
                        cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "04720001001";//11
                        cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                        cadena = cadena + completar(String.valueOf(cant_reg),10,"L"); 
                        cadena = cadena + completar(codigo_impuesto, 4, "R") + "100.0000";
                        cadena = cadena + completar(tarifa_impuesto,3,"L") + ".0000";
                        cadena = cadena + completar("0",15,"L") + ".0000" + completar(impuesto,15,"L") + ".0000011    ";       
                        cadena = cadena + "000.0000000.0000000.0000" + completar("0",15,"L") + ".0000";
                        cadena = cadena + retorno;
                        p.print(cadena);
                        cadena = "";
                        secuencia++;
                    }

                }

           //inicio linea informacion de las cuotas cxc
          /*$sql1=query($conex,"select numfact from  t_encabezadofact where fecha='$fechadocumento' and anulado='0' and idtercero=1") or die (mysqli_error($conex));
          while($row1=arreglo($sql1))
            {    
                  $nped=$row1['numfact']; 
                  $sqldetv=query($conex,"select sum(valoru*cant-descuento)vlr from t_detallefact where numfact='$nped' and idtercero=1") or die (mysqli_error($conex));
                  $rdev=arreglo($sqldetv);
                  $total+=$rdev['vlr'];
            }*/


                    cadena = cadena + completar(String.valueOf(secuencia),7,"L") + "03530301001";//1
                    cadena = cadena + completar(co, 3, "L") + "FVC" + completar(numDoc[1].toString(),8,"L");
                    cadena = cadena + completar("", 3, "R") + completar("", 8, "L") + completar("", 3, "L") + completar("", 15, "L") + ".0000";
                    cadena = cadena + "100.00" + fecha + completar("", 15, "L") + ".0000" + "000.00" + fecha;
                    cadena = cadena + retorno;
                    p.print(cadena);
                    cadena = "";
                    secuencia++;

          //fin linea informacion de las cuotas cxc
               
            }
            cadena = cadena + completar(String.valueOf(secuencia),7, "L") + "9999" + "0001001" + retorno;//1
            p.print(cadena);

                //}
            p.close();
            //out.close();
            //respuestaCsv = "/Siigo/" + respuestaCsv + "?faces-redirect=true";
        } catch (Exception e) {
            e.printStackTrace();
            //JsfUtil.addErrorMessage(e, "Numero de registro no puede ser mayor a 100.000");
        }
        //return respuestaCsv;
    }      

    private static String completar(String cad, int longitud, String tipo) {
        String relleno = "";
        if (cad.length() > longitud) {
            cad = cad.substring(0,longitud);
        } else {
            if (tipo.equals("L")) {
                for (int i = 0; i < longitud - cad.length(); i++) {
                    relleno = relleno + "0";
                }
                cad = relleno + cad;
            } else if (tipo.equals("M")){
                for (int i = 0; i < longitud - cad.length(); i++) {
                    relleno = relleno + ".";
                }
                cad = cad + relleno;
            } else {
                for (int i = 0; i < longitud - cad.length(); i++) {
                    relleno = relleno + " ";
                }
                cad = cad + relleno;
            }
        }
        return cad;
    }


    private static String linea_detalle(int secuencia, Object[] rset, String descripcion, String cuenta, long valor, long cantidad, long valorBase, String tipoCuenta, String tipoConc, String cencos) {
        String linea = "F";
        try {
            String concepto = "";
            /*callstmtServ = conn.prepareCall("{call CA_PKG_CALCULOS.pr_valores_siigo(?,?,?,?)}");
            callstmtServ.setString(1, rset.getString("CONCEPTO")+1);
            callstmtServ.registerOutParameter(2, Types.VARCHAR);
            callstmtServ.registerOutParameter(3, Types.VARCHAR);
            callstmtServ.registerOutParameter(4, Types.VARCHAR);
            callstmtServ.execute();*/
            //1 : Tipo de comprobante
            linea = rset[0].toString();
            //3 : Codigo de Comprobante - 11 : Numero de Documento 
            linea = linea + completar(rset[1].toString(),11,"L");
            //Secuencia
            linea = linea + completar(String.valueOf(secuencia), 5, "L");
            //13 : Nit - 3 : Sucursal 
            if (!cuenta.equals("2310010000")){
                String[] cedula = rset[2].toString().split("-");
                linea = linea + completar(cedula[0],13,"L");
            }else{
                linea = linea + completar("0",13,"L");
            }
            //linea = linea + completar(rset[3].toString(),3,"L");
            linea = linea + completar("0",3,"L");
            //Cuenta Contable
            //String ct = callstmt.getString(2);
            linea = linea +  completar(cuenta,10,"L");
            //linea = linea +  cuenta.getCuenta();
            //10 : Codigo del Producto
            linea = linea +  completar("0",13,"L");
            //linea = linea + callstmtServ.getString(3); // + "0";
            //linea = linea + cuentaServ.getCodigo(); // + "0";

            //8 : Fecha del Documento -    
            linea = linea + rset[5].toString();
            //4 : Centro de Costo 
            String centrocostos = "";
            if (tipoConc.equals("FTE")) {
                centrocostos = "0001";
            }else{
                centrocostos = completar(cencos,4,"L");
            }
            linea = linea + centrocostos;
            // 3 : Sub Centro de Costo 
            linea = linea + completar("0",3,"L");
            //50 : Descripcion del Movimiento          
            linea = linea + completar(descripcion,50,"R");
            //linea = linea + completar(cuentaServ.getDescripcion(), 50, "R");
            //callstmt.close();
            //callstmt = null;
            //callstmtServ.close();
            //callstmtServ = null;

            //Debito o Credito
            linea = linea + tipoCuenta;
            //13 : valor del Movimiento
            linea = linea + completar(String.valueOf(Math.round(valor)), 13, "L");//ok
            //2 : decimales valor del Movimiento
            linea = linea + completar(String.valueOf((valor - Math.round(valor)) * 100000), 5, "L").substring(1, 3);
            //15 : Base de retencion - 4 : Codigo del vendedor - 4 : Codigo de la ciudad - 3 : Codigo de la zona
            if (tipoConc.equals("FTE") || tipoConc.equals("ICA")) {
                linea = linea + completar(String.valueOf(valorBase), 15, "L");
                linea = linea + completar("0", 11, "L");
            } else {
                //15 : Base de retencion
                linea = linea + completar("0", 15, "L");
                //4 : Codigo del vendedor
                linea = linea + completar("1", 4, "L");
                //4 : Codigo de la ciudad
                linea = linea + completar(centrocostos, 4, "L");
                //3 : Codigo de la zona
                linea = linea + completar("0", 3, "L");
            };
            // 4: Codigo de la Bodega
            linea = linea + completar("0", 4, "L");
            //3 : Codigo de la Ubicacion
            linea = linea + completar("0", 3, "L");
            //linea = linea + "1";
            if (tipoConc.equals("FTE") || tipoConc.equals("ICA") || cuenta.equals("2205050000") || cuenta.equals("1380950000") || cuenta.equals("2310010000")) {
                linea = linea + completar("0", 15, "L");
            } else {
                //10 : Cantidad
                linea = linea + completar(String.valueOf(cantidad), 10, "L");
                //5 : decimales cantidad
                linea = linea + completar(String.valueOf((cantidad - Math.round(cantidad)) * 100000), 5, "L");
            };
            if (cuenta.equals("2205050000") || cuenta.equals("1380950000") || tipoConc.equals("ICA") || tipoConc.equals("REC")){
                //1 : Tipo Doc Cruce
                //linea = linea + " ";
                //3 : Codigo Comprobante Cruce - 11 : Numero de Doc Cruce
                //linea = linea + v_cadena.substring(1, 15);
                linea = linea + rset[0].toString();
                //3 : Codigo de Comprobante - 11 : Numero de Documento 
                linea = linea + completar(rset[1].toString(),11,"L");
                //3 : Secuencia del doc cruce
                linea = linea + completar("1", 3, "L");
               // linea = linea + completar("0", 3, "L");
                //8 : Fecha vencimiento doc cruce
                linea = linea + rset[5].toString();
                //4 : Codigo forma de pago
                linea = linea + completar("0", 4, "L");
            }else{              
                //1 : Tipo Doc Cruce
                linea = linea + " ";
                //3 : Codigo Comprobante Cruce - 11 : Numero de Doc Cruce
                //linea = linea + v_cadena.substring(1, 15);
                linea = linea + completar(" ", 3, "R");
                linea = linea + completar("0", 11, "L");
                //3 : Secuencia del doc cruce
                //linea = linea + completar(String.valueOf(1), 3, "L");
                linea = linea + completar("0", 3, "L");
                //8 : Fecha vencimiento doc cruce
                linea = linea + completar("0", 8, "L");
                //4 : Codigo forma de pago
                if (concepto.equals("ACID")){
                    linea = linea + completar("000", 4, "L");
                }else{
                    linea = linea + completar("000", 4, "L");
                }
            }
            //2 : Codigo del Banco
            linea = linea + completar("0", 2, "L");
            //Archivo 2
            //1 : Tipo Doc de pedido
            linea = linea + " ";
            //Codigo comprobante pedido hasta valor iva del movimiento
            // 3 + 11 + 3 + 2 + 15 + 15 + 3 + 11 + 4 + 13 + 4 + 13 + 4 + 13
            linea = linea + completar("0", 114, "L");
            linea = linea + "N";
            //1 : numero de pago - 11 : numero de cheque
            linea = linea + completar("0", 12, "L");
            //1 : Indicador tipo movimiento
            linea = linea + "N";
            linea = linea + completar(" ", 4, "R");
            linea = linea + completar(" ", 1, "R");
            linea = linea + completar(" ", 2, "R");
            linea = linea + completar("0", 2, "L");
            linea = linea + completar("", 4, "R");//ok
            linea = linea + completar(rset[1].toString(),11,"L");
            linea = linea + completar(rset[0].toString().substring(1), 3, "R");
            linea = linea + completar(" ", 7, "R");
            linea = linea + rset[5].toString();
            //linea = linea + completar("0", 8, "L");
            if (tipoConc.equals("FTE") || tipoConc.equals("ICA") || cuenta.equals("2205050000") || cuenta.equals("1380950000") || cuenta.equals("2310010000")) {
                linea = linea + completar("0", 13, "L");
                linea = linea + completar("0", 5, "L");
                linea = linea + completar("0", 18, "L");
                //--linea = linea + completar("0", 3, "L");
                linea = linea + " ";
                linea = linea + completar("0", 3, "L");
                linea = linea + completar(" ", 13, "R");
                linea = linea + completar("0", 48, "L");
                linea = linea + " ";
                linea = linea + completar("0", 29, "L");
            } else {
                linea = linea + completar(String.valueOf(Math.round(Math.rint(((Math.rint(((valor / cantidad) * 100000) / 100000)))))), 13, "L");
                linea = linea + completar(String.valueOf(Math.round(Math.rint(((Math.rint(((valor / cantidad) * 100000) / 100000) - Math.rint(((valor / cantidad) * 100000) / 100000) * 100000)) / 100000) * 100000)), 5, "L");
                linea = linea + completar("0", 18, "L");
                //--linea = linea + completar("0", 3, "L");
                linea = linea + " ";
                linea = linea + completar("0", 3, "L");
                linea = linea + completar(" ", 13, "R");
                linea = linea + completar("0", 48, "L");
                linea = linea + " ";
                linea = linea + completar("0", 29, "L");
            };
            linea = linea + completar("0", 10, "L"); //11
            linea = linea + completar(" ", 6, "R");
            linea = linea + completar("0", 4, "L");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linea;
    }
        
}
