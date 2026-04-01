/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import static co.com.mdmpall.procesos.GeneraPlanosTPP.procesarPlano;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Base64;
import org.apache.commons.io.FileUtils;

/**
 *
 * @author Usuario
 */
public class FileToBase64StringConversionUnitTest {

    private final String inputFilePath = "D:\\proyectos\\netbeans7\\PALLMDM\\web\\images\\ajaxloading.gif";
    private final String outputFilePath = "D:\\proyectos\\netbeans7\\PALLMDM\\\\web\\images\\ajaxloading.gif";

    public static void main2(String[] args) throws Exception {
        File inputFile = new File("D:\\proyectos\\netbeans7\\PALLMDM\\web\\images\\ajaxloading.gif");
        String enc = encodeFileToBase64Binary(inputFile);
        System.out.println(enc);
    }

    public static void main(String[] args) throws IOException {
        // load file from /src/test/resources
        File inputFile = new File("D:\\proyectos\\netbeans7\\PALLMDM\\web\\images\\ajaxloading.gif");

        byte[] fileContent = FileUtils.readFileToByteArray(inputFile);
        String encodedString = Base64
                .getEncoder()
                .encodeToString(fileContent);
        System.out.println(encodedString);
        System.out.println(encodedString.length());
        // create output file
        File outputFile = new File("D:\\proyectos\\netbeans7\\PALLMDM\\web\\images\\ajaxloading_copy.gif");

        // decode the string and write to file
        byte[] decodedBytes = Base64
                .getDecoder()
                .decode(encodedString);
        FileUtils.writeByteArrayToFile(outputFile, decodedBytes);

        if (FileUtils.contentEquals(inputFile, outputFile)) {
            int k = 0;
        };
    }

    private static String encodeFileToBase64Binary(File file) throws Exception {
        FileInputStream fileInputStreamReader = new FileInputStream(file);
        byte[] bytes = new byte[(int) file.length()];
        fileInputStreamReader.read(bytes);
        String enc = Base64.getEncoder().encodeToString(bytes);
        return enc;
    }


}
