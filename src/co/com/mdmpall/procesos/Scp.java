package co.com.mdmpall.procesos;

import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import java.io.File;
import java.io.IOException;

import static com.google.common.base.Preconditions.checkNotNull;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Scp extends SSHBase {

    private String remoteDirectory = ".";

    public static void main(String[] args) throws Exception {
        File f = null;//File.createTempFile("prefix-", ".xml");
        f = new File("F:\\proyectos\\pall\\mdm\\mdmCombos.json");
        Scp session = new Scp("172.18.1.46");
        session.setHost("172.18.1.46");
        session.setUsername("wlapp");
        session.setPassword("Emcali2017");
        //session.setKeyfile("/Users/bobb/.ssh/id_rsa");
        session.setTrust(true);
        session.setVerbose(true);
        session.setRemoteDirectory("/home/wlapp");
        /*session.setListener(new LogListener() {
            public void log(Level level, String message) {
                logger.log(level, message);
            }
        });*/
        session.setVerbose(true);
        session.upload(f, "F:\\proyectos\\pall\\mdm\\");
    }            
    public Scp(String host) {
        this(host, DEFAULT_SSH_PORT);
    }

    public Scp(String host, int port) {
        super(host, port);
    }

    /**
     * Configure remote target directory.
     *
     * @param remoteDirectory destination directory
     */
    public void setRemoteDirectory(String remoteDirectory) {
        this.remoteDirectory = checkNotNull(remoteDirectory);
    }

    /**
     * Upload file using SCP connection.
     *
     * @param file File to upload to destination
     * @param path
     * @throws IOException
     * @throws JSchException
     */
    public void upload(File file, String path) throws IOException, JSchException {
        
        Session session = null;
        try {
            session = openSession();
            String files;
            //System.out.println("files=");
            //System.out.println();
            File folder = new File(path);
            //System.out.println("folder="+folder);
            File[] listOfFiles = folder.listFiles();

            for (int i = 0; i < listOfFiles.length; i++) 
            {

                if (listOfFiles[i].isFile()) 
                {
                    files = listOfFiles[i].getName();
                   // System.out.println("hello here are files");
                    System.out.println(files);
                    ScpToMessage message = new ScpToMessage(session, listOfFiles[i], remoteDirectory, getVerbose());
                    if (listener.isPresent()) {
                        message.setLogListener(listener.get());
                    }
                    message.execute();
                }
            }
        } finally {
            if (session != null) {
                session.disconnect();
            }
        }
    }

    public void uploadFile(File file, String ruta) throws IOException, JSchException {
        
        Session session = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        try {
            session = openSession();
            //System.out.println("hello here are files");
            System.out.println(file.getAbsoluteFile().getAbsolutePath());
            ScpToMessage message = new ScpToMessage(session, file.getAbsoluteFile(), remoteDirectory, getVerbose());
            if (listener.isPresent()) {
                message.setLogListener(listener.get());
            }
            message.execute();
            //boolean success = file.renameTo(new File(file.getAbsoluteFile().getAbsolutePath()+".proc"));
        } finally {
            if (session != null) {
                session.disconnect();
            }
        }
    }

}
