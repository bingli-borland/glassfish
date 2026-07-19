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


//----------------------------------------------------------------------------
//
// Module:      ProxyChecker.java
//
// Description: Abstract interface for isProxy operation.
//
// Product:     com.sun.jts.CosTransactions
//
// Author:      Simon Holdsworth
//
// Date:        March, 1997
//----------------------------------------------------------------------------

package com.sun.jts.CosTransactions;

/**
 * Provides an ORB-neutral interface to support checking whether an object is
 * a proxy.
 *
 * @version 0.01
 *
 * @author Simon Holdsworth, IBM Corporation
 *
 * @see
 */
interface ProxyChecker {

    /**
     * Determines whether the given object represents a local or remote object.
     *
     * @param obj     The potential proxy.
     *
     * @return  Indicates whether the object is a proxy.
     *
     * @see
     */
    boolean isProxy(org.omg.CORBA.Object obj);
}
