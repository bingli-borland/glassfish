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

import java.io.IOException;

import org.jvnet.hk2.annotations.Contract;

/**
 * A class that is used to restore state  during deserialization
 *
 * @author Mahesh Kannan
 */
@Contract
public interface AnLingXinInputStreamHandler {

        public static final Object NULL_OBJECT = new Object();
	
	/**
	 * Called from JavaEEIOUtils' replaceObject. The implementation
	 *  must return the object that needs to be written out to the
	 *  stream OR null if it cannot handle the serialization of this
	 *  object
	 *  
	 */
	public Object resolveObject(Object obj) throws IOException;
	
	
}
