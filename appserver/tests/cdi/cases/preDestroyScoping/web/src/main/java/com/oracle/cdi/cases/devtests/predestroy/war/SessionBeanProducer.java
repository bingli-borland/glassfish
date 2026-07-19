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


package com.oracle.cdi.cases.devtests.predestroy.war;


import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.enterprise.context.ContextNotActiveException;
import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

import com.oracle.cdi.cases.devtests.predestroy.lib.EventLog;
import com.oracle.cdi.cases.devtests.predestroy.lib.PreDestroyConstants;
import com.oracle.cdi.cases.devtests.predestroy.lib.RequestBean;

import java.io.Serializable;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;


@SessionScoped
public class SessionBeanProducer implements Serializable {
    @Produces
    public UUID getUUID() {
        return uuidHolder.get();
    }

    @PostConstruct
    void constructed() {
        UUID uuid = UUID.randomUUID();
        uuidHolder.set(uuid);
        eventLog.add(PreDestroyConstants.CREATED + uuid);
    }

    @PreDestroy
    void destroy() {
        eventLog.add(PreDestroyConstants.PRODUCER_PRE_DESTROY_IN);
        try {
            requestBean.beanMethod();
        }
        catch (ContextNotActiveException th) {
            eventLog.add(PreDestroyConstants.EXPECTED_EXCEPTION);
        }
    }

    private final AtomicReference<UUID> uuidHolder = new AtomicReference<UUID>();
    @Inject private EventLog eventLog;
    @Inject private RequestBean requestBean;
}
