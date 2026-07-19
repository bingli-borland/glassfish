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


package ejb31.timer.methodintf;

@javax.ejb.Remote
public interface Stles {

    public boolean verifyTimers() throws Exception;
    public void createTimer() throws Exception;
}
