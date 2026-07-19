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


package com.astra.enterprise.api;

import java.util.concurrent.Future;
import java.util.List;

/**
 * Some operations may be asynchronous and need to provide their results
 * as a list of future objects
 *
 * @author Jerome Dochez
 */
public interface FutureProvider<T> {

    public List<Future<T>> getFutures();

}
