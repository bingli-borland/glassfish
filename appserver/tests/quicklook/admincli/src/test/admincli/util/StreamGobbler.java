/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package test.admincli.util;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


import java.io.*;

/**
 *
 * @author Administrator
 */
public class StreamGobbler extends Thread
{
    InputStream is;
    String type;
    private final StringBuffer stringBuffer = new StringBuffer();

    public StreamGobbler(InputStream is, String type)
    {
        this.is = is;
        this.type = type;
    }

    public void run()
    {
        try {
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            String line=null;
            while ( (line = br.readLine()) != null) {
                stringBuffer.append(type + ">" + line + "\n");
            }
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
         }
    }

    public String getOutput() {
        return stringBuffer.toString();
    }
}
