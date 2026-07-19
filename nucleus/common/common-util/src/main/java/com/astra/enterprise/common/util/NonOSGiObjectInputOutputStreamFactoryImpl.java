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
public class NonOSGiObjectInputOutputStreamFactoryImpl
        implements ObjectInputOutputStreamFactory
{
    public ObjectInputStream createObjectInputStream(InputStream in)
            throws IOException
    {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        return new ObjectInputStreamWithLoader(in, loader);
    }

    public ObjectOutputStream createObjectOutputStream(OutputStream out)
            throws IOException
    {
        return new ObjectOutputStream(out);
    }

    public Class<?> resolveClass(ObjectInputStream in, ObjectStreamClass desc)
            throws IOException, ClassNotFoundException
    {        
        return null;
    }

    public void annotateClass(ObjectOutputStream out, Class<?> cl) throws IOException
    {
        return;
    }
}
