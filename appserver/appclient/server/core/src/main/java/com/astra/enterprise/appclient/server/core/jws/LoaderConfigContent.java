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


package com.astra.enterprise.appclient.server.core.jws;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;

/**
 * Abstracts the OSGi configuration information so it can be served easily
 * via JNLP to Java Web Start.
 * 
 * @author tjquinn
 */
class LoaderConfigContent {

    private static final String OSGI_CONFIG_FILE_PATH = "config/osgi.properties";
    private final String content;
    
    LoaderConfigContent(final File installDir) throws FileNotFoundException, IOException {
        content = loadContent(configFileURI(installDir));
    }

    String content() {
        return content;
    }
    
    private String loadContent(final URI configFileURI) throws FileNotFoundException, IOException {
        final File configFile = new File(configFileURI);
        final FileReader fr = new FileReader(configFile);
        final StringBuilder sb = new StringBuilder();
        int charsRead;

        final char[] buffer = new char[1024];
        try {
            while ( (charsRead = fr.read(buffer)) != -1) {
                final String input = new String(buffer, 0, charsRead);
                sb.append(Util.toXMLEscapedInclAmp(input));
            }
            return sb.toString();
        } finally {
            fr.close();
        }
    }
    
    private URI configFileURI(final File installDir) {
        return installDir.toURI().resolve(OSGI_CONFIG_FILE_PATH);
    }
}
