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


package com.astra.enterprise.uberjar.osgimain;

import java.io.InputStream;
import java.util.logging.Logger;

/**
 * @author bhavanishankar@dev.java.net
 */

public class OSGIModule {

    private static final Logger logger = Logger.getLogger("embedded-glassfish");

    private String location;
    private InputStream contentStream;
    private String bundleSymbolicName;
    private ExceptionHandler exceptionHandler = new ExceptionHandler();
    private boolean explicitlyClosed;

    public void close() {
        explicitlyClosed = true;
        try {
            if (contentStream != null) {
                contentStream.close();
                contentStream = null;
            }
        } catch (Exception ex) {
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public InputStream getContentStream() {
        return contentStream;
    }

    public void setContentStream(InputStream contentStream) {
        this.contentStream = contentStream;
    }

    public ExceptionHandler getExceptionHandler() {
        return exceptionHandler;
    }

    @Override
    public String toString() {
        return super.toString() + " :: location = " + location;
    }

    public String getBundleSymbolicName() {
        return bundleSymbolicName;
    }

    public void setBundleSymbolicName(String bundleSymbolicName) {
        this.bundleSymbolicName = bundleSymbolicName;
    }

    class ExceptionHandler {

        public void handle(Exception ex) {
            if (!explicitlyClosed) {
//                logger.warning(ex.getMessage());
            }
        }
    }

}
