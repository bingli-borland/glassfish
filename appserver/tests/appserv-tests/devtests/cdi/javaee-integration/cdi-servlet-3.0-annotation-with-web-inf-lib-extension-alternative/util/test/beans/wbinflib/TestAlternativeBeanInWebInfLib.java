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


package test.beans.wbinflib;

import javax.enterprise.inject.Alternative;

@Alternative
public class TestAlternativeBeanInWebInfLib extends TestBeanInWebInfLib {
    public static boolean ALTERNATIVE_BEAN_HAS_BEEN_CALLED = false;
    public TestAlternativeBeanInWebInfLib(){
        System.out.println("**************** Alternative Bean in web-inf/lib created");
    }

    @Override
    public String testInjection() {
        ALTERNATIVE_BEAN_HAS_BEEN_CALLED = true;
        System.out.println("*************** testinjection in alternative bean in web-inf/lib called");
        return "Alternative";
    }
    
    public static void clearStatus(){
        ALTERNATIVE_BEAN_HAS_BEEN_CALLED = false;
    }
}
