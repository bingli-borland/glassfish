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


package com.sun.ejb.containers;

import java.io.Serializable;

import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.TimerTask;

import javax.ejb.Timer;

import com.sun.logging.LogDomains;

/*
 * JDK timer task for timer expirations.  
 *
 * @author Kenneth Saks
 */
public class EJBTimerTask extends TimerTask {
    
    private Date timeout_;
    private TimerPrimaryKey timerId_;
    private EJBTimerService timerService_;

    EJBTimerTask(Date timeout, TimerPrimaryKey timerId, 
                 EJBTimerService timerService)
    { 
        timeout_ = timeout;
        timerId_ = timerId;
        timerService_ = timerService;
    }
    
    public void run() {
        // Delegate to Timer Service.
        timerService_.taskExpired(timerId_);
    }
    
    public Date getTimeout() {
        return timeout_;
    }

} 

