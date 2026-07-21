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


package com.sun.enterprise.container.common.spi.util;

import org.jvnet.hk2.annotations.Contract;

import com.sun.enterprise.container.common.spi.util.AstraOutputStreamHandler;

import java.io.*;

/**
 * A contract that defines a set of methods to serialize / deserialze Java EE
 *  objects (even if they are not directly serializable).
 *
 * Some of the objects that are expected to be serialized / de-serialized are
 *   a) Local EJB references
 *   b) EJB Handles
 *   c) JNDI (sub) contexts
 *   d) (Non serializable) StatefulSessionBeans
 *
 * @author Mahesh Kannan
 * 
 */
@Contract
public interface JavaEEIOUtils {
	
    public ObjectInputStream createObjectInputStream(InputStream is, boolean resolveObject, ClassLoader loader)
	    throws Exception;

    public ObjectOutputStream createObjectOutputStream(OutputStream os, boolean replaceObject)
	    throws IOException;

    public byte[] serializeObject(Object obj, boolean replaceObject)
	    throws java.io.IOException;

    public Object deserializeObject(byte[] data, boolean resolveObject, ClassLoader appClassLoader)
            throws Exception;
    
    public void addGlassFishOutputStreamHandler(AstraOutputStreamHandler handler);
    
    public void removeGlassFishOutputStreamHandler(AstraOutputStreamHandler handler);
    
    public void addGlassFishInputStreamHandler(AstraInputStreamHandler handler);
    
    public void removeGlassFishInputStreamHandler(AstraInputStreamHandler handler);

}
