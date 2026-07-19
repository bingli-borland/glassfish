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


package com.sun.ejb.containers;

import com.astra.enterprise.iiop.spi.EjbService;
import com.sun.enterprise.deployment.EjbDescriptor;
import org.jvnet.hk2.annotations.Service;

/**
 *
 */
@Service
public class EjbIiopServiceImpl implements EjbService {


    public EjbDescriptor ejbIdToDescriptor(long ejbId) {

        // Ejb container util might not have been initialized yet if this is being
        // called from a security interceptor callback during the initial portions
        // of lazy-orb naming service initialization.  Just return null if
        // it's not available since in that case the id can not be for an EJB anyway.
        //
        return EjbContainerUtilImpl.isInitialized() ?
                EjbContainerUtilImpl.getInstance().getDescriptor(ejbId) : null;

    }
    

}
