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


package com.astra.enterprise.api.admin.config;

import java.util.logging.Logger;

/**
 * Context passed at the time of CreateDomain to modules with some initial config.
 *
 * @author Nandini Ektare
 */
public class DomainContext {
    /**
     * The logger the module with intial config should use.
     */

    Logger moduleLogger;

    public Logger getLogger() {
        return moduleLogger;
    }

    public void setLogger(Logger logger) {
        moduleLogger = logger;
    }

    /**
     * The type of domain created
     */

    String domainType;

    public String getDomainType() {
        return domainType;
    }

    public void setDomainType(String domainType) {
        this.domainType = domainType;
    }
}
