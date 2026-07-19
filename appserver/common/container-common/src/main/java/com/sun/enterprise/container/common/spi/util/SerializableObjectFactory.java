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

import java.io.Serializable;

/**
 * An interface that creates an Object that was serialized using
 * IndirectlySerializable
 * 
 * @author Mahesh Kannan
 */

public interface SerializableObjectFactory extends Serializable {

	public Object createObject() throws java.io.IOException;

}
