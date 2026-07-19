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


package com.astra.enterprise.internal.deployment;

import com.astra.enterprise.api.deployment.ApplicationContainer;
import com.astra.enterprise.api.deployment.ApplicationContext;

/**
 * Generic implementation of the ApplicationContainer interface
 *
 * @author Jerome Dochez
 */
public class GenericApplicationContainer implements ApplicationContainer {

    final ClassLoader cl;

    public GenericApplicationContainer(ClassLoader cl) {
        this.cl = cl;
    }

    public Object getDescriptor() {
        return null;  //To change body of implemented methods use File | Settings | File Templates.
    }

    public boolean start(ApplicationContext startupContext) throws Exception {
        return true;
    }

    public boolean stop(ApplicationContext stopContext) {
        return true;
    }

    public boolean suspend() {
        return false;  //To change body of implemented methods use File | Settings | File Templates.
    }

    public boolean resume() throws Exception {
        return false;  //To change body of implemented methods use File | Settings | File Templates.
    }

    public ClassLoader getClassLoader() {
        return cl;
    }
}
