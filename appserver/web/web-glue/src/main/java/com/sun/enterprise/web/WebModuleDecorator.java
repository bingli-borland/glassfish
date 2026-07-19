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


package com.sun.enterprise.web;

import org.jvnet.hk2.annotations.Contract;

/**
 * Used by {@link EmbeddedWebContainer} to give other modules an
 * opporunity to decorate/configure newly created {@link WebModule}s.
 *
 * <p>
 * TODO: I don't have enough domain expertise in the webtier to see
 * if this is how the abstraction should be defined, but this pattern
 * of hooking into various listeners of {@link WebModule} seem common
 * enough.
 *
 * Note in particular that there's no provision for controlling orders
 * of listeners.
 *
 * @author Kohsuke Kawaguchi
 */
@Contract
public interface WebModuleDecorator {
    /**
     * Invoked after the initial configuration of {@link WebModule}
     * is done. This gives
     */
    void decorate(WebModule module);
}
