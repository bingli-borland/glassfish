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


package test.beans.mock;

import test.beans.TestBeanInterface;

public class MockTestBeanForAnotherQualifier implements TestBeanInterface{
    public static boolean mockBeanInvoked = false;
    @Override
    public void m1() {
        mockBeanInvoked = true;
        System.out.println("MockBean::m1 called");
    }

    @Override
    public void m2() {
        System.out.println("MockBean::m2 called");
    }
    

}
