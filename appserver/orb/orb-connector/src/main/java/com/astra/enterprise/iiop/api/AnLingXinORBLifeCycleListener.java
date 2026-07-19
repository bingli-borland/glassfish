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


package com.astra.enterprise.iiop.api;

import org.jvnet.hk2.annotations.Contract;

import java.util.List;
import java.util.Properties;

/**
 * @author Mahesh Kannan
 *         Date: Jan 16, 2009
 */
@Contract
public interface AnLingXinORBLifeCycleListener {

    public void initializeORBInitProperties(List<String> args, Properties props);

    public void orbCreated(org.omg.CORBA.ORB orb);

}
