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


package test.servlet;

import javax.inject.Inject;

import test.beans.TestBeanInterface;
import test.beans.artifacts.InjectViaAtEJB;
import test.beans.artifacts.NoInterfaceBeanView;

public class FooBean {

    @Inject
    @InjectViaAtEJB
    @NoInterfaceBeanView
    TestBeanInterface testBeanEJB;
    
    public TestBeanInterface getBean(){
        return testBeanEJB;
    }

}
