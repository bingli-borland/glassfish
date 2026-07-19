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


package test.beans;

import javax.enterprise.context.RequestScoped;
import javax.enterprise.inject.Disposes;
import javax.enterprise.inject.Produces;

public class BeanSetup {
    public static boolean disposeCalledForPreferred = false;
    public static String disposeCalledForTestQualifierError = "";

    @RequestScoped
    @Produces
    @Preferred
    public TestRequestScopedBean get(TestRequestScopedBean trs) {
        return trs;
    }

    void dispose(@Disposes @Preferred TestRequestScopedBean trs) {
        System.out
                .println("Dispose method in BeanSetup for Preferred called");
        disposeCalledForPreferred = true;
    }

    @RequestScoped
    @Produces
    @TestQualifier
    public TestRequestScopedBean getTestQualifier(TestRequestScopedBean trs) {
        return trs;
    }

    //test injection of TestBean in this disposer method
    void disposeTestQualifier(
            @Disposes @TestQualifier TestRequestScopedBean trs, TestBean tb) {
        System.out
                .println("Dispose method in BeanSetup for testQualifier called");
        if (tb != null) {
            disposeCalledForTestQualifierError = "dispose method for testqualifier " +
            		"called without injecting TestBean";
        }
    }

}
