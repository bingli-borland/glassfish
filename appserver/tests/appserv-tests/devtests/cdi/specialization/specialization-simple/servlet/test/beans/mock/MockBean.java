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


package test.beans.mock;

import javax.enterprise.context.RequestScoped;

import test.beans.TestBeanInterface;
import test.beans.artifacts.MockStereotype;
import test.beans.artifacts.Preferred;
import test.beans.artifacts.Transactional;

@MockStereotype
@Preferred
@RequestScoped
@Transactional
public class MockBean implements TestBeanInterface{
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
