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


package com.sun.appserv.connectors.internal.api;

import javax.transaction.xa.XAResource;

/**
 * ResourceHandle interface to be used by transaction manager components
 *
 * @author Marina Vatkina
 */

public interface ResourceHandle {

    public boolean isTransactional();

    //TODO V3 not needed as of now.
    public boolean isEnlistmentSuspended();

    public void setEnlistmentSuspended(boolean enlistmentSuspended);

    public XAResource getXAResource();

    public boolean supportsXA();

    public Object getComponentInstance();

    public void setComponentInstance(Object instance);

    public void closeUserConnection() throws PoolingException;

    public boolean isEnlisted();

    public boolean isShareable();

    public void destroyResource();
}
