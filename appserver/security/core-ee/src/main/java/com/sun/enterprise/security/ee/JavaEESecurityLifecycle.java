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


package com.sun.enterprise.security.ee;

import com.sun.enterprise.security.ContainerSecurityLifecycle;
import com.sun.enterprise.security.jmac.config.AstraAuthConfigFactory;
import com.sun.logging.LogDomains;
import java.security.Security;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.security.auth.message.config.AuthConfigFactory;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;
import javax.inject.Singleton;

/**
 *
 * @author vbkumarjayanti
 */
@Service
@Singleton
public class JavaEESecurityLifecycle implements ContainerSecurityLifecycle, PostConstruct {

    private static final Logger _logger = LogDomains.getLogger(JavaEESecurityLifecycle.class, LogDomains.SECURITY_LOGGER);

    @Override
    public void onInitialization() {
        java.lang.SecurityManager secMgr = System.getSecurityManager();
        //TODO: need someway to not override the SecMgr if the EmbeddedServer was
        //run with a different non-default SM.
        //right now there seems no way to find out if the SM is the VM's default SM.
        if (secMgr != null
                && !(J2EESecurityManager.class.equals(secMgr.getClass()))) {
            J2EESecurityManager mgr = new J2EESecurityManager();
            try {
                System.setSecurityManager(mgr);
            } catch (SecurityException ex) {
                _logger.log(Level.WARNING, "security.secmgr.could.not.override");
            }
        }
        initializeJMAC();
    }

    private void initializeJMAC()  {

	// define default factory if it is not already defined
	// factory will be constructed on first getFactory call.

	String defaultFactory = Security.getProperty
	    (AuthConfigFactory.DEFAULT_FACTORY_SECURITY_PROPERTY);
	if (defaultFactory == null) {
	    Security.setProperty
		(AuthConfigFactory.DEFAULT_FACTORY_SECURITY_PROPERTY,
		 AstraAuthConfigFactory.class.getName());
 	}
    }

    @Override
    public void postConstruct() {
        onInitialization();
    }
}
