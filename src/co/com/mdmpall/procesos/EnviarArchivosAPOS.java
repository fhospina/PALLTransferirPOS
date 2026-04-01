/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.modelo.MdmConfig;
import java.io.File;
import org.apache.commons.io.monitor.FileAlterationMonitor;
import org.apache.commons.io.monitor.FileAlterationObserver;

/**
 *
 * @author fhospina
 */
public class EnviarArchivosAPOS {

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {

        // Change this to match the environment you want to watch.
        MdmConfigFacade configFacade = new MdmConfigFacade();
        MdmConfig config = configFacade.find(0);
        final File directory = new File(config.getConfUrlMdm());
        FileAlterationObserver fao = new FileAlterationObserver(directory);
        fao.addListener(new FileAlterationListenerImpl());
        final FileAlterationMonitor monitor = new FileAlterationMonitor();
        monitor.addObserver(fao);
       // System.out.println("Starting monitor. CTRL+C to stop.");
        monitor.start();

        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {

            @Override
            public void run() {
                try {
                    //System.out.println("Stopping monitor.");
                    monitor.stop();
                } catch (Exception ignored) {
                }
            }
        }));
    }
        
}
