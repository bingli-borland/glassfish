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


package com.astra.enterprise.jacc.test.mr8;

public interface HelloStateful {

    public String hello(String name);

    public boolean inRole(String roleName);

    public void methodAuthUser();

    public void methodAnyAuthUser();
}
