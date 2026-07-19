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
 * ConnectorVisitor.java
 *
 */

package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.ConnectorDescriptor;
import org.jvnet.hk2.annotations.Contract;

/**
 * This class defines a Visitor API for the DOL connector descriptor. 
 *
 * @author  Sheetal Vartak
 * @version 
 */
@Contract
public interface ConnectorVisitor extends ComponentVisitor {

    /**
     * visits an connector descriptor
     * @param an connector descriptor
     */
    public void accept(ConnectorDescriptor descriptor);    

}

