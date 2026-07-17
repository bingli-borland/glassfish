/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * AppClientVisitor.java
 *
 */

package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.ApplicationClientDescriptor;

/**
 * This class defines a Visitor API for the DOL application client descriptor. 
 *
 * @author  Sheetal Vartak
 * @version 
 */
public interface AppClientVisitor extends ComponentVisitor {

    /**
     * visits an application client descriptor
     * @param an application client descriptor
     */
    public void accept(ApplicationClientDescriptor descriptor);    

}

