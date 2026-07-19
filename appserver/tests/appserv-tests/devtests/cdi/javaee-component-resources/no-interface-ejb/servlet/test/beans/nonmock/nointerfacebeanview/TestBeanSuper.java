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


package test.beans.nonmock.nointerfacebeanview;

import test.beans.TestBeanInterface;
import test.ejb.nointerfacebeanview.TestNoInterfaceEJB;

abstract class TestBeanSuper implements TestBeanInterface {
    
    abstract TestNoInterfaceEJB getTestEJB();

    @Override
    public String runTests() {
        String s = "";
        if (!getTestEJB().m2DefinedInSuperClass())
            s += "Cannot call method defined in super class";
        if (!getTestEJB().m3DefinedInEJB())
            s += "Cannot call method defined in EJB";
        return s;
    }

}
