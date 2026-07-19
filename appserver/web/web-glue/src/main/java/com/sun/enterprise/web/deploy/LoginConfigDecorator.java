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


package com.sun.enterprise.web.deploy;

import com.sun.enterprise.deployment.web.LoginConfiguration;
import org.apache.catalina.deploy.LoginConfig;
import org.apache.catalina.util.RequestUtil;

/**
 * Decorator of class <code>org.apache.catalina.deploy.LoginConfig</code>
 *
 * @author Jean-Francois Arcand
 */

public class LoginConfigDecorator extends LoginConfig {


    // ----------------------------------------------------------- Constructors

    private LoginConfiguration decoree;
    
    private String errorPage;
    
    private String loginPage;
    
    public LoginConfigDecorator(LoginConfiguration decoree){
        this.decoree = decoree;
        
        String errorPage = RequestUtil.urlDecode(decoree.getFormErrorPage());
        if (!errorPage.startsWith("/")){
            errorPage = "/" + errorPage;
        }
        setErrorPage(errorPage);
        
        String loginPage = RequestUtil.urlDecode(decoree.getFormLoginPage());
        if (!loginPage.startsWith("/")){
            loginPage = "/" + loginPage;
        }     
        setLoginPage(loginPage);
        setAuthMethod(decoree.getAuthenticationMethod());
        setRealmName(decoree.getRealmName());
    }


}
