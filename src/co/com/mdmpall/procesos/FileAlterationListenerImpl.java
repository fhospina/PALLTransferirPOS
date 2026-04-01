/*
 * Copyright 2013 Blue Lotus Software, LLC.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
/*
 * $Id$
 */
package co.com.mdmpall.procesos;

import co.com.mdmpall.control.MdmConfigFacade;
import co.com.mdmpall.control.MdmPuntosFacade;
import co.com.mdmpall.modelo.MdmConfig;
import co.com.mdmpall.modelo.MdmPuntos;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;

/**
 *
 * @author John Yeary
 * @version 1.0
 */
public class FileAlterationListenerImpl implements FileAlterationListener {
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
    /**
     * {@inheritDoc}
     */
    @Override
    public void onStart(final FileAlterationObserver observer) {
      //  System.out.println("aqui The WindowsFileListener has started on " + observer.getDirectory().getAbsolutePath());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onDirectoryCreate(final File directory) {
      //  System.out.println(directory.getAbsolutePath() + " was created.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onDirectoryChange(final File directory) {
      //  System.out.println(directory.getAbsolutePath() + " wa modified");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onDirectoryDelete(final File directory) {
     //   System.out.println(directory.getAbsolutePath() + " was deleted.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onFileCreate(final File file) {
        MdmConfigFacade configFacade = new MdmConfigFacade();
        MdmConfig config = configFacade.find(0);
        MdmPuntosFacade puntosFacade = new MdmPuntosFacade();
        List<MdmPuntos> puntos = puntosFacade.findNativeAll();
        File f = null;//File.createTempFile("prefix-", ".xml");
        try{            
            for (MdmPuntos punto : puntos) {
                if (punto.getPuntCodigo()==14){
                    f = new File(file.getAbsoluteFile().getAbsolutePath());
                    //System.out.println(file.getAbsoluteFile() + " was created.");
                    Scp session = new Scp(punto.getPuntNombrehost());
                    session.setHost(punto.getPuntIpvpn());
                    session.setUsername("root");
                    session.setPassword("pvs.pall");
                    //session.setKeyfile("/root/.ssh/id_rsa");
                    session.setTrust(true);
                    session.setVerbose(true);
                    //System.out.println("333 - " + config.getConfValor());
                    session.setRemoteDirectory(config.getConfUrlMdm());
                    session.setVerbose(true);
                    session.uploadFile(f,config.getConfUrlMdm());       

                    //System.out.println("444");
                }
            }
            String fecha = sdf.format(new Date());
          //  System.out.println(config.getConfValor() + file.getName());
            Path FROM = Paths.get(config.getConfUrlMdm() + file.getName());
            Path TO = Paths.get("/opt/pospall/procesadosMDM/" + file.getName() + "_" + fecha);
            Files.move(FROM, TO);//, options);

            /*session.setListener(new LogListener() {
                public void log(Level level, String message) {
                    logger.log(level, message);
                }
            });*/
        }catch(Exception e){
           // e.printStackTrace();
        }finally{
            configFacade = null;
            config = null;
            puntosFacade = null;
            puntos = null;
            f = null;
            System.gc();
            System.runFinalization();
            System.gc();        
        }        
    }
    
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void onFileChange(final File file) {
       // System.out.println(file.getAbsoluteFile() + " was created.");
        //System.out.println("----------> length: " + file.length());
        //System.out.println("----------> last modified: " + new Date(file.lastModified()));
        //System.out.println("----------> readable: " + file.canRead());
        //System.out.println("----------> writable: " + file.canWrite());
        //System.out.println("----------> executable: " + file.canExecute());
        onFileCreate(file);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onFileDelete(final File file) {
     //   System.out.println(file.getAbsoluteFile() + " was deleted.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onStop(final FileAlterationObserver observer) {
        //System.out.println("The WindowsFileListener has stopped on " + observer.getDirectory().getAbsolutePath());
    }
}
