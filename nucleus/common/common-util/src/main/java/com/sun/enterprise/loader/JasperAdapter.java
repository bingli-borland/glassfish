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


package com.sun.enterprise.loader;

import java.net.URL;

/**
 * Represents an interface that must be implemented by classloaders
 * that don't extend URLClassLoader and are installed as the parent
 * classloader for web applications.
 *
 * This is used by the JSP engine to construct the classpath to pass to
 * javac during JSP compilation.
 */
public interface JasperAdapter {

    /**
     * Returns the search path of URLs for loading classes and resources.
     */
    public URL[] getURLs();
}
