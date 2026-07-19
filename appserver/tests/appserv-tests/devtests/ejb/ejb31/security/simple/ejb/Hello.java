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


package com.acme;

import java.util.concurrent.*;

public interface Hello {

    public void protectedSyncRemote();

    public void unprotectedSyncRemote();

    public Future<Object> protectedAsyncRemote();

    public Future<Object> unprotectedAsyncRemote();

    public void testProtectedSyncLocal();

    public void testProtectedAsyncLocal();

    public void testUnprotectedSyncLocal();

    public void testUnprotectedAsyncLocal();

}
