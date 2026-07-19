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
 * ThreadLocalData.java
 * $Id: ThreadLocalData.java,v 1.3 2005/12/25 04:10:36 tcfujii Exp $
 * $Date: 2005/12/25 04:10:36 $
 * $Revision: 1.3 $
 */

package com.sun.enterprise.admin.monitor.callflow;

import java.util.List;
import java.util.Map;

/**
 * This interface provides access to the thread local call flow data.
 *
 * @author Ram Jeyaraman
 * @date August 21, 2005
 */
public interface ThreadLocalData {
    
    String getRequestId();

    String getMethodName();

    String getApplicationName();

    String getModuleName();
    
    String getComponentName();
    
    String getComponentType();
    
    String getTransactionId();
    
    String getSecurityId();
}
