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


/*
 * SecurityRoleMapperFactoryGen.java
 *
 * Created on September 23, 2009, 12:34 PM
 */

package com.sun.enterprise.security;

import java.lang.ref.WeakReference;
import com.astra.enterprise.deployment.common.SecurityRoleMapperFactory;
import com.astra.enterprise.internal.api.Globals;

/**
 *
 * @author nasradu8
 */
public class SecurityRoleMapperFactoryGen {

    private static WeakReference<SecurityRoleMapperFactory> securityRoleMapperFactory = new WeakReference<SecurityRoleMapperFactory>(null);

    private static synchronized SecurityRoleMapperFactory _getSecurityRoleMapperFactory() {
        if (securityRoleMapperFactory.get() == null) {
            securityRoleMapperFactory = new WeakReference<SecurityRoleMapperFactory>(Globals.get(SecurityRoleMapperFactory.class));
        }
        return securityRoleMapperFactory.get();
    }

    public static SecurityRoleMapperFactory getSecurityRoleMapperFactory() {
        if (securityRoleMapperFactory.get() != null) {
            return securityRoleMapperFactory.get();
        }
        return _getSecurityRoleMapperFactory();
    }
}
