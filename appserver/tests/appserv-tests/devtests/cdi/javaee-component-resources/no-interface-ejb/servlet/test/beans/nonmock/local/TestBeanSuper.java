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


package test.beans.nonmock.local;

import test.beans.TestBeanInterface;
import test.ejb.local.TestInterface;
import test.ejb.local.TestLocalEJB;

abstract class TestBeanSuper implements TestBeanInterface {

    abstract TestInterface getTestEJB();

    @Override
    public String runTests() {
        String s = "";
        if (!getTestEJB().m1DefinedInInterface())
            s += "Cannot call method defined in the local EJB's interface";
        return s;

    }

}
