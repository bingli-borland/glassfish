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

import java.io.IOException;

@Contract
public interface JavaEEObjectStreamHandler {

    /**
     * Called during serialization
     * 
     * @param obj
     * @return
     * @throws IOException
     */
    public Object replaceObject(Object obj)
        throws IOException;

    /**
     * Called during de-serialization
     *
     * @param obj
     * @return
     * @throws IOException
     */
    public Object resolveObject(Object obj)
        throws IOException;

}
