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


package eetimer;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

@Singleton
@Startup()
public class StartupSingletonBean {
    public static final long SECONDS_TO_EXPIRE = 120;
    public static final String TIMER_INFO = "timer created by StartupSingletonBean";

    @EJB
    private CreateTimersBean createTimerBean;

    @PostConstruct
    private void postConstruct() {
        createTimerBean.createTimer(SECONDS_TO_EXPIRE * 1000, TIMER_INFO);
    }

}
