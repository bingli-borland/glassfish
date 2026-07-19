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


/*
 * RequestType.java
 * $Id: RequestType.java,v 1.4 2005/12/25 04:10:35 tcfujii Exp $
 * $Date: 2005/12/25 04:10:35 $
 * $Revision: 1.4 $
 */

package com.sun.enterprise.admin.monitor.callflow;

public enum RequestType {
    REMOTE_WEB, REMOTE_EJB, REMOTE_ASYNC_MESSAGE, TIMER_EJB, REMOTE_WEB_SERVICE;
}
