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


package org.apache.naming.resources;

import java.util.jar.JarFile;

/**
 * This interface provides a list of jars to search resources.
 * It is an internal contract between resources and WebappClassLoader.
 * This should "not" be used for other purposes.
 *
 * @author Shing Wai Chan
 */
public interface JarFileResourcesProvider {
    public JarFile[] getJarFiles();
}
