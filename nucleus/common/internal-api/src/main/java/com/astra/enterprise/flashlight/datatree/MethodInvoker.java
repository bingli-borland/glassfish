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


package com.astra.enterprise.flashlight.datatree;

import java.lang.reflect.Method;

/**
 * A method implementation can be setup to return a value for a particular statistic
 * On a call to {@link com.astra.enterprise.flashlight.datatree.TreeNode#getValue()}, the method
 * object on the instance is invoked
 * @author Harpreet Singh
 */
public interface MethodInvoker extends TreeElement {

    void setMethod (Method m);

    Method getMethod ();

    void setInstance (Object i);

    Object getInstance ();
}
