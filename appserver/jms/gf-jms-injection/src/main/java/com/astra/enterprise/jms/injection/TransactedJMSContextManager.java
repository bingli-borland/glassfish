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


package com.astra.enterprise.jms.injection;

import javax.transaction.TransactionScoped;

@TransactionScoped
public class TransactedJMSContextManager extends AbstractJMSContextManager {
    public TransactedJMSContextManager() {
        super();
    }

    public String getType() {
        return "TransactionScoped";
    }
}
