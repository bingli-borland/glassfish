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


package com.sun.s1asdev.appclient.appcpath.client;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;
import com.sun.s1asdev.appclient.appcpath.lib.LibUtil;
import java.net.URL;
import javax.sound.midi.SysexMessage;

/**
 *
 * @author tjquinn
 */
public class TestAPPCPATH {
    
    private static SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    /**
     * Creates a new instance of TestAPPCPATH
     */
    public TestAPPCPATH() {
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.err.println(TestAPPCPATH.class.getClassLoader().getClass().getName());
        int status = 1;
        try {
            stat.addDescription("Testing APPCPATH");
            new TestAPPCPATH().run(args);
            status = 0;
        } catch (Throwable thr) {
            System.err.println("Client detected the following error:");
            thr.printStackTrace();
        } finally {
            stat.printSummary("APPCPATH");
            System.exit(status);
        }
        
    }
    
    private void run(String[] args) throws Throwable {
        /*
         *Use a class in the other jar file.  The APPCPATH env. var.
         *should point to this jar file as the client is run.
         */
        System.err.println("Attempting to instantiate LibUtil...");
        boolean passExpected = (args[0].equalsIgnoreCase("pass"));
        /*
         *args[0] will be either PASS or FAIL, depending on the expected outcome.
         */
        try {
            LibUtil lu = new LibUtil();
            stat.addStatus("APPCPATH test", passExpected ? stat.PASS : stat.FAIL);
        } catch (Throwable thr) {
            stat.addStatus("APPCPATH test", passExpected ? stat.FAIL : stat.PASS);
            throw thr;
        }
}

}
