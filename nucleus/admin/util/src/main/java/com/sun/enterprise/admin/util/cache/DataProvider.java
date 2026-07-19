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


package com.sun.enterprise.admin.util.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jvnet.hk2.annotations.Contract;

/** Provides ability to convert some instance into {@code byte[]} and back.<br/>
 * Implementations of this interface are located using standard {@code ServiceLoader}
 *
 * @author mmares
 */
@Contract
public interface DataProvider {
    
    public boolean accept(Class clazz);
    
//    public byte[] toByteArray(Object o);
    
    public void writeToStream(Object o, OutputStream stream) throws IOException;
    
//    public Object toInstance(byte[] data, Class clazz);
    
    public Object toInstance(InputStream stream, Class clazz) throws IOException;
    
}
