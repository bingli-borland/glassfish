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


package com.astra.enterprise.common.util;

import java.io.*;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface ObjectInputOutputStreamFactory
{
    ObjectInputStream createObjectInputStream(InputStream in) throws IOException;
    ObjectOutputStream createObjectOutputStream(OutputStream out) throws IOException;

    public Class<?> resolveClass(ObjectInputStream in, ObjectStreamClass desc)
            throws IOException, ClassNotFoundException;


    public void annotateClass(ObjectOutputStream out, Class<?> cl) throws IOException;

}
