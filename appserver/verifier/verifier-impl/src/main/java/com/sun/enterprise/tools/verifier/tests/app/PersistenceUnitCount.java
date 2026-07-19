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


package com.sun.enterprise.tools.verifier.tests.app;

import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.deployment.Application;
import com.sun.enterprise.tools.verifier.tests.AbstractPersistenceUnitCount;


/**
 * @author bshankar@sun.com
 * @see AbstractPersistenceUnitCount
 */
public class PersistenceUnitCount extends AbstractPersistenceUnitCount {
    
    protected Application getRootDescriptor(Descriptor descriptor) {
        return Application.class.cast(descriptor);
    }
    
}

