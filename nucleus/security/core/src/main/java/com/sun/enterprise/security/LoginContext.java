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


package com.sun.enterprise.security;

import com.sun.enterprise.security.auth.login.common.LoginException;
import com.sun.enterprise.security.common.AppservAccessController;
import java.security.PrivilegedAction;

import com.sun.enterprise.security.auth.login.ClientPasswordLoginModule;
import com.sun.enterprise.security.auth.login.LoginContextDriver;
import com.sun.enterprise.security.common.SecurityConstants;
import java.util.logging.*;
import com.sun.logging.*;

/** 
 * This class is kept for CTS. Ideally we should move away from it.
 * The login can be done via the following call:
 * <pre>
 * // Initialize the ORB.
 * try {
 *   LoginContext lc = new LoginContext();
 *   lc.login("john", "john123");
 * } catch (LoginException le) {
 *   le.printStackTrace();
 * }
 *
 *
 * </PRE>
 *
 * Ideally the login should be done with the system property -Dj2eelogin.name and -Dj2eelogin.password
 *
 * @author Harpreet Singh (hsingh@eng.sun.com)
 */

public final class LoginContext {
    
    private static Logger _logger=null;
    static{
       _logger = SecurityLoggerInfo.getLogger();
   }

    private boolean guiAuth = false;

    // declaring this different from the Appcontainer as 
    // this will be called from standalone clients.
    public javax.security.auth.callback.CallbackHandler handler = null;
    
    /**
     * Creates the LoginContext with the defauly callback handler
     */
    public LoginContext () {
	handler = new com.sun.enterprise.security.auth.login.LoginCallbackHandler(guiAuth);
    }
    
    /** 
     * Login method to login username and password
     */
    public void login(String user, String pass) throws LoginException{
	final String username = user;
	final String password = pass;
	AppservAccessController.doPrivileged(new PrivilegedAction() {
	    public java.lang.Object run() {
		
		System.setProperty(ClientPasswordLoginModule.LOGIN_NAME,
				   username);
		System.setProperty(ClientPasswordLoginModule.LOGIN_PASSWORD, 
				   password);

		    return null;
		}
	    });
	// Since this is  a private api and the user is not supposed to use
	// this. We use the default the LoginCallbackHandler.
	LoginContextDriver.doClientLogin(SecurityConstants.USERNAME_PASSWORD,handler);
    }
    
    /** This method has been provided to satisfy the CTS Porting Package 
     * requirement for logging in a certificate
     */
    public void login(String username, byte[] authData) 
	throws LoginException{
    
	    // do nothing
    }

}



