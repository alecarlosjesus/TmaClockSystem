/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package tma.classe;

import org.apache.commons.vfs.FileChangeEvent;
import org.apache.commons.vfs.FileListener;
import timer.TimerTest;
import tma.teste.TmaCentral;

/**
 *
 * @author ajesu3
 */
public class CustomFileListener implements FileListener{


    static String starta = "Parado";
    public TmaCentral tma = new TmaCentral();
    public TimerTest tme  = new TimerTest();

    public void fileCreated(FileChangeEvent fce) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void fileDeleted(FileChangeEvent fce) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void fileChanged(FileChangeEvent fce) throws Exception {
        this.starta = "Start";
        //tma.pegaString();
        tme.go();

    }

    public String startClock(){
        return this.starta;
    }

}
