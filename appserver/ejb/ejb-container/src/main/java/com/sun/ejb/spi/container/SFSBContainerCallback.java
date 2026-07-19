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

import java.io.IOException;

/**
 *@author Mahesh Kannan
 */

public interface SFSBContainerCallback {

    public ClassLoader getClassLoader();

    public int getPassivationBatchCount();

    public void invokePeriodically(long delay, long periodicity, Runnable target);

    public void activateEJB(Object sessionKey,
            StatefulEJBContext ctx, Object cookie);

    public boolean passivateEJB(StatefulEJBContext ctx);

    public boolean isPassivationCapable();

    public byte[] serializeContext(StatefulEJBContext ctx) throws IOException;

    public Object deserializeData(byte[] data) throws Exception;

}
