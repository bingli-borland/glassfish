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


package test.ejb.timer;

import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.ejb.Timer;
import javax.inject.Inject;

import test.beans.BeanToTestTimerUse;
import test.beans.TestApplicationScopedBean;
import test.beans.TestRequestScopedBean;

@Stateless
public class TestEJBTimerBean {
    @Inject
    BeanToTestTimerUse bean;
    @Inject
    TestApplicationScopedBean tasb;
    @Inject
    TestRequestScopedBean trsb;

    /**
     * Default constructor.
     */
    public TestEJBTimerBean() {
    }

    // We assume that the other tests would atleast take 2 seconds
    // and this timer bean would get invoked
    @SuppressWarnings("unused")
    @Schedule(second = "*/2", minute = "*", hour = "*", dayOfWeek = "*", dayOfMonth = "*", month = "*", year = "*", info = "MyTimer")
    private void scheduledTimeout(final Timer t) {
        System.out.println("@Schedule called at: " + new java.util.Date());
        System.out.println("trsb: " + trsb + " tasb " + tasb);
        if (tasb != null && trsb != null) {
            bean.setResult(true);
        }
    }
}
