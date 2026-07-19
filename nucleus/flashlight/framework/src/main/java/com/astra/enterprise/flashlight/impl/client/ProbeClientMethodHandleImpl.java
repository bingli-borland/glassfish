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


package com.astra.enterprise.flashlight.impl.client;

import com.astra.enterprise.flashlight.client.ProbeClientInvoker;
import com.astra.enterprise.flashlight.client.ProbeClientMethodHandle;
import com.astra.enterprise.flashlight.provider.FlashlightProbe;

/**
 * @author Mahesh Kannan
 * @author Byron Nevins
 */
public class ProbeClientMethodHandleImpl
        implements ProbeClientMethodHandle {

    private int clientMethodId;
    private boolean enabled = true;
    private ProbeClientInvoker clientMethodInvoker;
    private FlashlightProbe probe;

    public ProbeClientMethodHandleImpl(int id, ProbeClientInvoker invoker, FlashlightProbe probe) {
        this.clientMethodId = id;
        this.clientMethodInvoker = invoker;
        this.probe = probe;
    }

    @Override
    public int getId() {
        return clientMethodId;
    }

    @Override
    public synchronized boolean isEnabled() {
        return enabled;
    }

    @Override
    public synchronized void enable() {
        probe.addInvoker(clientMethodInvoker);
        enabled = true;
        ProbeProviderClassFileTransformer.transform(probe.getProviderClazz());
    }

    @Override
    public synchronized void disable() {
        probe.removeInvoker(clientMethodInvoker);
        enabled = false;
        ProbeProviderClassFileTransformer.untransform(probe.getProviderClazz());
    }
}
