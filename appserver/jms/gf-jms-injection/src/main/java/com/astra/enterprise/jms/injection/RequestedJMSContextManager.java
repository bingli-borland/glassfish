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

import javax.enterprise.context.RequestScoped;

@RequestScoped
public class RequestedJMSContextManager extends AbstractJMSContextManager {
    public RequestedJMSContextManager() {
        super();
    }

    public String getType() {
        return "RequestScoped";
    }
}
