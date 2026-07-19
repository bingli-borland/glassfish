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


package com.sun.enterprise.naming.spi;

import org.jvnet.hk2.annotations.Contract;

import com.astra.enterprise.api.naming.NamingObjectProxy;

import javax.naming.Context;
import javax.naming.NamingException;

@Contract
public interface NamingObjectFactory
    extends NamingObjectProxy {

    /**
     * Tells if the result of create() is cacheable. If so
     * the naming manager will replace this object factory with
     * the object itself.
     *
     * @return true if the result of create() can be cached
     */
    public boolean isCreateResultCacheable();

}
