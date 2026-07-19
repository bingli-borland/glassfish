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

/**
 * @author <a href="mailto:arjav.desai@oracle.com">Arjav Desai</a>
 */

public interface TransactionScopedCDIEventHelper {

    void fireInitializedEvent(TransactionScopedCDIEventPayload payload);
    void fireDestroyedEvent(TransactionScopedCDIEventPayload payload);
}
