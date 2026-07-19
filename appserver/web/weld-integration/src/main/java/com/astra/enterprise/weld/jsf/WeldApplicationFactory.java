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


package com.astra.enterprise.weld.jsf;

import javax.faces.application.Application;
import javax.faces.application.ApplicationFactory;

public class WeldApplicationFactory extends ApplicationFactory {
    
    private ApplicationFactory delegate;
   
    private Application application;

    // required for CDI
    public WeldApplicationFactory() {

    }
    public WeldApplicationFactory(ApplicationFactory delegate) {
        this.delegate = delegate;
    }
   
    @Override
    public void setApplication(Application application) {
        this.application = application;
        delegate.setApplication(application);
    }

    @Override
    public Application getApplication() {
        if (application == null) {
            application = new WeldApplication(delegate.getApplication());
        }
        return application;
    }
}
