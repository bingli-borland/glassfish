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


package com.sun.enterprise.deployment;

import org.jvnet.hk2.annotations.Contract;

/**
 * this really should not exist but we can't move some of our DOL classes out of the
 * DOL into the respective container (jaxws in this case) so we have to use this
 * workarounds
 *
 * @author Jerome Dochez 
 */
@Contract
public interface WSDolSupport {

    public String getProtocolBinding(String value);

    public String getSoapAddressPrefix(String protocolBinding);

    public void setServiceRef(Class annotatedClass, ServiceReferenceDescriptor ref);

    public  Class getType(String className) throws ClassNotFoundException;

}
