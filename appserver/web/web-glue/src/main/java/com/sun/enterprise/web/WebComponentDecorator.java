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
 * Used to decorate a web component before it is put to service.
 * e.g., WebBeans module may like to perform additional injection
 * in a servlet or a filter.
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 */
@Contract
public interface WebComponentDecorator<T>
{
    /**
     * Decoare a web component.
     * @param webComponent web component to be decorated.
     * @param wm web module which owns this web component.
     */
    void decorate(T webComponent, WebModule wm);
}
