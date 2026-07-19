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

import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.Singleton;
import javax.ejb.TimedObject;
import javax.ejb.Timer;
import javax.ejb.TimerService;

@Singleton
public class CreateTimersBean implements TimedObject {
    private static final Logger logger = Logger.getLogger(CreateTimersBean.class.getName());

    @Resource
    private TimerService timerService;

    public Timer createTimer(long milliSeconds, Serializable info) {
        return timerService.createTimer(milliSeconds, info);
    }

    public void ejbTimeout(Timer timer) {
        logger.log(Level.INFO, "in ejbTimeout, timer: {0}, info: {1}",
                new Object[]{timer, timer.getInfo()});
    }
}
