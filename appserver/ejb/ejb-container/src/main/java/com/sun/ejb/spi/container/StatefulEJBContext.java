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


package com.sun.ejb.spi.container;

import javax.ejb.SessionContext;

/**
 *@author Mahesh Kannan
 */

public interface StatefulEJBContext {

    public long getLastAccessTime();

    public boolean canBePassivated();

    public SessionContext getSessionContext();

    public boolean existsInStore();

    public void setExistsInStore(boolean val);
    
    public long getVersion();
    
    public long incrementAndGetVersion();

    public void setVersion(long versionInBackingStore);

}
