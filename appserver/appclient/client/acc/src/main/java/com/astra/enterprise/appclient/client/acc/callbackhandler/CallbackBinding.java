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


package com.astra.enterprise.appclient.client.acc.callbackhandler;

import javax.security.auth.callback.Callback;
import javax.swing.JComponent;

/**
 * Interface which all bindings must implement.
 * 
 * @author tjquinn
 */
public interface CallbackBinding<C extends Callback> {
    public void finish();
    public void setCallback(C callback);
    
    public interface GUI<C extends Callback> extends CallbackBinding<C> {
        public JComponent getComponent();
    }

    public interface Text<C extends Callback> extends CallbackBinding<C> {
        public void run();
    }
}
