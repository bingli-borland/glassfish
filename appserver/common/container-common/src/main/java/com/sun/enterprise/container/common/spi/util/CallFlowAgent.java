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


package com.sun.enterprise.container.common.spi.util;

import org.jvnet.hk2.annotations.Contract;
import com.sun.enterprise.container.common.spi.util.EntityManagerMethod;
import com.sun.enterprise.container.common.spi.util.EntityManagerQueryMethod;

@Contract
public interface CallFlowAgent {

    public boolean isEnabled();

    public void entityManagerMethodStart(EntityManagerMethod val);

    public void entityManagerMethodEnd();

    public void entityManagerQueryStart(EntityManagerQueryMethod val);

    public void entityManagerQueryEnd();
    
}
