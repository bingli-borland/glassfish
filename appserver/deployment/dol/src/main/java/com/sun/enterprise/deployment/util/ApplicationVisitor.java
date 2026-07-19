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


import com.sun.enterprise.deployment.Application;
import org.jvnet.hk2.annotations.Contract;

/**
 * This interface defines a cisitor API for the Application related DOL descriptors
 *
 * @author  Jerome Dochez
 * @version 
 */
@Contract
public interface ApplicationVisitor extends ComponentVisitor {
    
    /**
     * visit an application object
     * @param application the application descriptor
     */
    public void accept(Application application);
}

