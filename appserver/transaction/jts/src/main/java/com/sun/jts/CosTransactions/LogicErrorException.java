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
// Module:      LogicErrorException.java
//
// Description: Internal logic error exception.
//
// Product:     com.sun.jts.CosTransactions
//
// Author:      Simon Holdsworth
//
// Date:        March, 1997
//----------------------------------------------------------------------------

package com.sun.jts.CosTransactions;

/**
 * This class provides an exception which can be thrown to indicate that
 * some sort of logic error has occurred.
 *
 * @version 0.01
 *
 * @author Simon Holdsworth, IBM Corporation
 *
 * @see
 */

//----------------------------------------------------------------------------
// CHANGE HISTORY
//
// Version By     Change Description
//   0.01  SAJH   Initial implementation.
//----------------------------------------------------------------------------

class LogicErrorException extends Exception {

    String reason = "";

    /**
     * Constructs the LogicErrorException with a reason string.
     *
     * @param reason  The reason identifier.
     *
     * @return
     *
     * @see
     */
    LogicErrorException(String reason) {
        super();
    }

    /**
     * Converts the LogicErrorException to a string.
     *
     * @param
     *
     * @return  The string representation.
     *
     * @see
     */
    public String toString() {
        return super.toString() + ", reason("/*#Frozen*/ + reason + ")"/*#Frozen*/;
    }
}
