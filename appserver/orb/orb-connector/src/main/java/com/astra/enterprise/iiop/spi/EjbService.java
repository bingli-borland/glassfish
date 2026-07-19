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


package com.astra.enterprise.iiop.spi;

import java.rmi.*;
import org.jvnet.hk2.annotations.Contract;

import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Provides general EJB container services needed by iiop glue code.
 */
@Contract
public interface EjbService {


    EjbDescriptor ejbIdToDescriptor(long ejbId);



}
    

