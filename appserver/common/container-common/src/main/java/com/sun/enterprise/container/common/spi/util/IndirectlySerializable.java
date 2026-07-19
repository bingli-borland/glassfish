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

/**
 * An interface that allows Non-Serializable objects to be persisted. Any non
 * serializable object that needs to be persisted needs to implement this
 * interface. The getSerializableObjectFactory() method will be called to get a
 * SerilizableObjectFactory that can be persisted. The SerializableObjectFactory
 * can later be de-serialized and the createObject() will be invoked to get the
 * original Non-Serializable object. It is assumed that the
 * SerializableObjectFactory contains enough data that can be used to restore
 * the original state of the object that existed at the time of Serilization
 * 
 * @author Mahesh Kannan
 */
@Contract
public interface IndirectlySerializable {

	public SerializableObjectFactory getSerializableObjectFactory()
			throws java.io.IOException;

}
