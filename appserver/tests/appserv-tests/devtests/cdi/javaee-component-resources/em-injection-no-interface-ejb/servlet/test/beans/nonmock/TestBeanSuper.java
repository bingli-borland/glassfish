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

import javax.inject.Inject;

import test.beans.TestBeanInterface;
import test.ejb.TestNoInterfaceEJB;

abstract class TestBeanSuper implements TestBeanInterface {
    
    abstract TestNoInterfaceEJB getTestEJB();

    @Override
    public boolean m1() {
        System.out.println("TestBean::m1 called");
        return getTestEJB().m1().equals("Hello:m1");
    }

    @Override
    public boolean m2() {
        System.out.println("TestBean::m2 called");
        System.out.println("Calling TestNoInterfaceEJB from TestBean");
        return getTestEJB().m2().equals("Hello:m2");
    }


}
