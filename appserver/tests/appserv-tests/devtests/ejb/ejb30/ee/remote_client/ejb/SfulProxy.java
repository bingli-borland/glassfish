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


package com.sun.s1asdev.ejb.ejb30.ee.remote_client;

import javax.ejb.Remote;

@Remote
public interface SfulProxy {

    public boolean initialize();

    public String sayHello();

    public String sayRemoteHello();

    public void doCheckpoint();

}
