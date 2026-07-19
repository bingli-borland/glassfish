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


package org.jvnet.hk2.config;

/**
 * Used for bringing in {@link ConfigBeanProxy} to the habitat.
 * @author Kohsuke Kawaguchi
 */
public class NoopConfigInjector extends ConfigInjector {
    public void inject(Dom dom, Object target) {
    }

    public void injectElement(Dom dom, String elementName, Object target) {
    }

    public void injectAttribute(Dom dom, String attributeName, Object target) {
    }
}
