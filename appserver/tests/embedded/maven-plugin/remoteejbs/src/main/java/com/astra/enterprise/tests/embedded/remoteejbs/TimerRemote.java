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


package com.astra.enterprise.tests.embedded.remoteejbs;

import javax.ejb.Remote;

/**
 * @author bhavanishankar@dev.java.net
 */
@Remote
public interface TimerRemote {

    void createTimer() throws Exception;

    boolean verifyTimer() throws Exception;
}
