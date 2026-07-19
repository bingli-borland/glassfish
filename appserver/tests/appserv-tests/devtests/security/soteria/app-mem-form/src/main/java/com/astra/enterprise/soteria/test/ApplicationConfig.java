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


package org.glassfish.soteria.test;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;


@ApplicationScoped
@Named("appConfig")
public class ApplicationConfig {
    public String getLoginPage(){
        return login_page;
    }
    private String login_page = "/login-servlet";
    private String error_page = "/login-error-servlet";

    public String getErrorPage() {
        return error_page;
    }
}
