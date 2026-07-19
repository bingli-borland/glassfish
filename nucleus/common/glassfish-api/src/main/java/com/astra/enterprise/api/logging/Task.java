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


package com.astra.enterprise.api.logging;

/**
 * Created by IntelliJ IDEA.
 * User: dochez
 * Date: May 24, 2007
 * Time: 1:10:38 PM
 * To change this template use File | Settings | File Templates.
 */
public interface Task<T> {

    public T run();
}
