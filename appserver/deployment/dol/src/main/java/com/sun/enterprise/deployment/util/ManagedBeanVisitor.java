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


package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.*;

import java.util.Iterator;

public interface ManagedBeanVisitor extends ComponentVisitor {
    
    public void accept(ManagedBeanDescriptor managedBean);
    

}

