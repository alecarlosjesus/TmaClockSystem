
package tma.classe;

import org.apache.commons.vfs.FileObject;
import org.apache.commons.vfs.FileSystemException;
import org.apache.commons.vfs.FileSystemManager;
import org.apache.commons.vfs.VFS;
import org.apache.commons.vfs.impl.DefaultFileMonitor;
import tma.teste.TmaCentral;


/**
 *
 * @author ajesu3
 */
public class ClockMonitorFile {


    public static void capturedChanged() throws FileSystemException {


        FileSystemManager fsManager = VFS.getManager();
        FileObject listendir = fsManager.resolveFile("C:/teste/teste.txt");
        DefaultFileMonitor fm = new DefaultFileMonitor(new TmaCentral());
        fm.setRecursive(false);
        fm.addFile(listendir);
        fm.run();
        


    }
    public static void main(String args[]) throws FileSystemException{

        capturedChanged();

    }

}
