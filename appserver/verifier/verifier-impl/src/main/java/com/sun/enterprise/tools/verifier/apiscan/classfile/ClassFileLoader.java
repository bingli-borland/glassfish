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


/*
 * ClassFileLoader.java
 *
 * Created on August 13, 2004, 9:05 PM
 */

package com.sun.enterprise.tools.verifier.apiscan.classfile;

import java.io.IOException;

/**
 * This is loader for ClassFile similar to what ClassLoader is for class in
 * Java.
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface ClassFileLoader {
    /**
     * @param externalClassName class name in external form. This is same as
     *                          what is used in java.lang.ClassLoader.load() or
     *                          Class.forName(). It is upto the implementation
     *                          to decide if they want to use caching or not.
     * @return The {@link ClassFile} loaded.
     * @throws IOException if specified class could not be found.
     * @see ClassFile
     */
    ClassFile load(String externalClassName) throws IOException;
}
