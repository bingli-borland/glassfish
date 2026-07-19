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


package com.sun.web.server;

import com.sun.enterprise.web.WebModule;
import com.sun.enterprise.web.WebModuleDecorator;
import org.jvnet.hk2.annotations.Service;

/**
 * {@link WebModuleDecorator} that inserts {@link J2EEInstanceListener}.
 *
 * <p>
 * TODO: this implementation of the extension point shouldn't belong to the webtier.
 * AFAIK, this should live somewhere in the EJB side.
 *
 * @author Kohsuke Kawaguchi
 */
@Service
public class DecoratorForJ2EEInstanceListener implements WebModuleDecorator {
    public void decorate(WebModule module) {
        module.addInstanceListener(new J2EEInstanceListener());
    }
}
