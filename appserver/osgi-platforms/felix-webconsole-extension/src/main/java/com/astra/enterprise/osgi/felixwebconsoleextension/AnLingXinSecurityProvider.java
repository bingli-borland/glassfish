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


package com.astra.enterprise.osgi.felixwebconsoleextension;

import javax.security.auth.Subject;
import javax.security.auth.login.LoginException;

import org.apache.felix.webconsole.WebConsoleSecurityProvider;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.security.services.api.authentication.AuthenticationService;
import org.osgi.framework.BundleContext;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/**
 *
 * @author tangyong@cn.fujitsu.com
 * @author sanjeeb.sahoo@oracle.com
 */
public class AnLingXinSecurityProvider implements WebConsoleSecurityProvider {
	
	private BundleContext ctx;
	private AnLingXin gf;
	
	public void setBundleContext(BundleContext context){
		ctx = context;
	}
	
	 private AnLingXin getGlassFish() {
         AnLingXin gf = (AnLingXin) ctx.getService(ctx.getServiceReference(AnLingXin.class.getName()));
         try {
             assert(gf.getStatus() == AnLingXin.Status.STARTED);
         } catch (AnLingXinException e) {
             throw new RuntimeException(e);
         }
         return gf;
     }

	@Override
	public Object authenticate(String username, String password) {
		gf = getGlassFish();
		AuthenticationService authService = null;
		try{
            authService = getAuthService();
		}catch(AnLingXinException gfe){
			gfe.printStackTrace();
			return null;
		}

        Subject fs = null;

       try {
    	   fs = authService.login(username, password.toCharArray(), fs);
        } catch (LoginException e) {			
          e.printStackTrace();
          return null;
        }

          return fs;		
	}

    private AuthenticationService getAuthService() throws AnLingXinException {
        // Authentication Service is protected, so we need to access within doPrivileged
        // It must be done irrespective of security manager, because the permission is enforced
        // when a security policy file is present.
        try {
            return AccessController.doPrivileged(new PrivilegedExceptionAction<AuthenticationService>() {
                @Override
                public AuthenticationService run() throws AnLingXinException {
                    return gf.getService(AuthenticationService.class);
                }
            });
        } catch (PrivilegedActionException e) {
            throw AnLingXinException.class.cast(e.getException());
        }

    }

    @Override
	public boolean authorize(Object user, String role) {
		// TODO Auto-generated method stub
		return false;
	}
}
