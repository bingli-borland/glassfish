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


/*
 * BytecodePreprocessor.java
 *
 * Created on May 22, 2002, 4:54 PM
 */

package com.sun.appserv;

/**
 * Third party tool vendors may implement this interface to provide code
 * instrumentation to the application server.
 *
 * This interface is retained for compatibility reasons, new implementations
 * should use the com.astra.enterprise.api.BytecodePreprocessor interface.
 */
public interface BytecodePreprocessor
    extends com.astra.enterprise.api.BytecodePreprocessor {
}
