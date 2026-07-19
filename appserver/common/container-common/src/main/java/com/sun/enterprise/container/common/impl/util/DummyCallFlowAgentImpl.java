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


package com.sun.enterprise.container.common.impl.util;

import org.jvnet.hk2.annotations.Service;

import javax.inject.Singleton;
import com.sun.enterprise.container.common.spi.util.CallFlowAgent;
import com.sun.enterprise.container.common.spi.util.EntityManagerMethod;
import com.sun.enterprise.container.common.spi.util.EntityManagerQueryMethod;

@Service
@Singleton
public class DummyCallFlowAgentImpl
    implements CallFlowAgent {

    public boolean isEnabled() {return false;}

    public void entityManagerMethodStart(EntityManagerMethod val) {}

    public void entityManagerMethodEnd() {}

    public void entityManagerQueryStart(EntityManagerQueryMethod val) {}

    public void entityManagerQueryEnd() {}
}
