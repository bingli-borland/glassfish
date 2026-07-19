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


package com.astra.enterprise.cdi.transaction;

import javax.enterprise.context.Destroyed;
import javax.enterprise.context.Initialized;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.transaction.TransactionScoped;

/**
 * @author <a href="mailto:arjav.desai@oracle.com">Arjav Desai</a>
 */

public class TransactionScopedCDIEventHelperImpl implements TransactionScopedCDIEventHelper {

    @Inject @Initialized(TransactionScoped.class) Event<TransactionScopedCDIEventPayload> trxScopeInitializedEvent;
    @Inject @Destroyed(TransactionScoped.class) Event<TransactionScopedCDIEventPayload> trxScopeDestroyedEvent;

    @Override
    public void fireInitializedEvent(TransactionScopedCDIEventPayload payload) { trxScopeInitializedEvent.fire(payload); }

    @Override
    public void fireDestroyedEvent(TransactionScopedCDIEventPayload payload) {
        trxScopeDestroyedEvent.fire(payload);
    }

}
