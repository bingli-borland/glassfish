/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.s1asdev.ejb.ejb30.ee.local_sfsb;

import javax.ejb.Remote;

@Remote
public interface SfulDriver {

    public String sayHello();

    public boolean initialize();

    public boolean doRefAliasingTest();

    public void doCheckpoint();

    public void createManySfulEJBs(int count);

    public void checkGetRef();

    public boolean useSfulGreeter();
}
