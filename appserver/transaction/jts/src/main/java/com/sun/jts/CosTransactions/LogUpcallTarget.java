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
// Module:      LogUpcallTarget.java
//
// Description: Log short-on-storage upcall interface.
//
// Product:     com.sun.jts.CosTransactions
//
// Author:      Simon Holdsworth
//
// Date:        March, 1997
//----------------------------------------------------------------------------

package com.sun.jts.CosTransactions;

/**
 * The LogUpcallTarget interface provides an operation that the log will call
 * in the event it goes short-on-storage. This class must be sub-classed in
 * order to implement the method that will handle the situation.
 *
 * @version 0.01
 *
 * @author Simon Holdsworth, IBM Corporation
 *
 * @see
 */

interface LogUpcallTarget {

    /**
     * This is the upcall which is called by the log file.
     *
     * @param
     *
     * @return
     *
     * @see
     */
    void upcall(int reason);
}
