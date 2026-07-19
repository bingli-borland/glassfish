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


package com.astra.enterprise.weld;

import com.astra.enterprise.api.deployment.ApplicationContainer;
import com.astra.enterprise.api.deployment.ApplicationContext;

public class WeldApplicationContainer implements ApplicationContainer {

    public WeldApplicationContainer() {
    }

    public Object getDescriptor() {
        return null;
    }
   
    public boolean start(ApplicationContext startupContxt) {

        return true;
    }

    public boolean stop(ApplicationContext stopContext) {

        return true;
    }

    public boolean suspend() {
        return false;
    }

    public boolean resume() {
        return false;
    }

    public ClassLoader getClassLoader() {
        return null;
    }
}

