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


package com.sun.enterprise.util.net;

import com.sun.enterprise.util.CULoggerInfo;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;


public class JarURIPattern {
    private static final Logger logger = CULoggerInfo.getLogger();

    /**
     * This method is used to extract URI of jar entries that match
     * a given pattern.
     * @param uri
     * @param pattern
     */
    public static List<String> getJarEntries(URI uri, Pattern pattern) {
        List<String> results = new ArrayList<String>();   

        File file = null;
        try {
            file = new File(uri);
        } catch(Exception ex) {
            // ignore
        }
        if (file == null || file.isDirectory()) {
            return results;
        } 

        String fileName = file.getName();

        // only look at jar file
        if (fileName.endsWith(".jar")) {
            JarFile jarFile = null;
            try {
                jarFile = new JarFile(new File(uri));
                Enumeration<JarEntry> entries = jarFile.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = (JarEntry)entries.nextElement();
                    String entryName = entry.getName();
                    if (pattern.matcher(entryName).matches()) {
                        results.add(entryName);
                    }
                }
            } catch(Exception ex) {
                if (logger.isLoggable(Level.WARNING)) {
                    logger.log(Level.WARNING, 
                            CULoggerInfo.getString(CULoggerInfo.exceptionJarOpen, fileName), 
                            ex);
                }
                throw new RuntimeException(ex);
            } finally {
                if (jarFile != null) {
                    try {
                        jarFile.close();
                    } catch (Throwable t) {
                        // Ignore
                    }
                }
            }
        }

        return results;
    }
    
}
