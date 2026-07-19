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

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;

import test.beans.TestBeanInterface;
import test.ejb.HelloNoInterfaceLocalViewSfulEJB;
import test.ejb.HelloNoInterfaceLocalViewSlessEJB;


@SessionScoped
public class TestBean implements TestBeanInterface, Serializable{
    public static boolean testBeanInvoked = false;
    
    @Inject
    HelloNoInterfaceLocalViewSfulEJB sfulEJB;

    @Inject
    HelloNoInterfaceLocalViewSlessEJB slessEJB;
    
    @Override
    public void setState(String s) {
        testBeanInvoked = true;
        System.out.println("TestBean::m1 called");
        sfulEJB.setState(s);
    }

    @Override
    public String getState() {
        System.out.println("TestBean::m2 called");
        return sfulEJB.getState();
    }

    @Override
    public String toString(){
        return "TestBean::ejb=" + sfulEJB;
    }

    @Override
    public void method1() {
        slessEJB.method1("World");
    }

}
