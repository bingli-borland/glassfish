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


package com.sun.enterprise.universal.process;

import com.sun.enterprise.universal.io.SmartFile;
import com.sun.enterprise.util.OS;
import java.io.*;
import java.util.*;

/**
 * Very simple initial implementation
 * If it is useful there are plenty of improvements that can be made...
 * @author bnevins
 */
public class JavaClassRunner {
    public JavaClassRunner(String classpath, String[] sysprops, String classname, String[] args) throws IOException{
        if(javaExe == null)
            throw new IOException("Can not find a jvm");

        if(!ok(classname))
            throw new IllegalArgumentException("classname was null");

        List<String> cmdline = new LinkedList<String>();
        cmdline.add(javaExe.getPath());

        if(ok(classpath)) {
            cmdline.add("-cp");
            cmdline.add(classpath);
        }

        if(sysprops != null)
            for(String sysprop : sysprops) 
                cmdline.add(sysprop);

        cmdline.add(classname);

        if(args != null)
            for(String arg : args)
                cmdline.add(arg);

        ProcessBuilder pb = new ProcessBuilder(cmdline);
        Process p = pb.start();
        ProcessStreamDrainer.drain(classname, p);
    }

    private boolean ok(String s) {
        return s != null && s.length() > 0;
    }

    private static final File javaExe;

    static{
        String javaName = "java";

        if(OS.isWindows())
            javaName = "java.exe";

        final String    javaroot    = System.getProperty("java.home");
        final String    relpath     = "/bin/" + javaName;
        final File      fhere       = new File(javaroot + relpath);
        File            fthere      = new File(javaroot + "/.." + relpath);

        if(fhere.isFile())
            javaExe = SmartFile.sanitize(fhere);
        else if(fthere.isFile())
            javaExe = SmartFile.sanitize(fthere);
        else
            javaExe = null;
    }
}
