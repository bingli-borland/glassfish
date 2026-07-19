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


package com.astra.enterprise.flashlight.client;


import org.jvnet.hk2.annotations.Contract;

import java.util.Collection;
import java.util.List;

import com.astra.enterprise.flashlight.provider.FlashlightProbe;

/**
 * @author Mahesh Kannan
 *         Date: Jan 27, 2008
 */
@Contract
public interface ProbeClientMediator {

    public Collection<ProbeClientMethodHandle> registerListener(Object listener);

    public Collection<ProbeClientMethodHandle> registerListener(Object listener, String invokerId);

    public void transformProbes(Object listener, List<FlashlightProbe> probes);
}
