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


package com.sun.enterprise.security.integration;

/**
 *
 * Constants used by SecurityModule and also Constants Exported by Security Module for Other Modules
 */
public interface SecurityConstants {
    //TODO: Not a very good idea, revisit.
    public static final String WEB_PRINCIPAL_CLASS="com.sun.enterprise.security.web.integration.WebPrincipal";
    //TODO V3: Temporary till we have AppContainer integration design sorted out
    public static final int APPCONTAINER_CERTIFICATE = 2;
}
