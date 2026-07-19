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


package test.beans.nonmock;

import javax.enterprise.context.RequestScoped;

import test.beans.TestBeanInterface;
import test.beans.artifacts.LeakQualifier;
import test.beans.artifacts.Transactional;

@Transactional
@RequestScoped
@LeakQualifier
public class AnotherTestBeanWithLeakQualifier implements TestBeanInterface{
    public static boolean testBeanInvoked = false;

    @Override
    public void m1() {
        testBeanInvoked = true;
        System.out.println("TestBean::m1 called");
    }

    @Override
    public void m2() {
        System.out.println("TestBean::m2 called");
    }

}
