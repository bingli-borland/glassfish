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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/config/AuditModuleConfigTest.java,v 1.6 2007/05/05 05:23:54 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:23:54 $
*/
package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.base.Container;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.config.AMXConfig;
import com.sun.appserv.management.config.AuditModuleConfig;
import com.sun.appserv.management.config.SecurityServiceConfig;

import java.util.Map;


/**
 */
public final class AuditModuleConfigTest
        extends ConfigMgrTestBase {
    static final String CLASSNAME = "com.sun.enterprise.security.Audit";

    public AuditModuleConfigTest() {
        if (checkNotOffline("ensureDefaultInstance")) {
            ensureDefaultInstance(getConfigConfig().getSecurityServiceConfig());
        }
    }


    public static String
    getDefaultInstanceName() {
        return getDefaultInstanceName("AuditModuleConfig");
    }


    public static AuditModuleConfig
    ensureDefaultInstance(final SecurityServiceConfig securityServiceConfig) {
        AuditModuleConfig result =
                securityServiceConfig.getAuditModuleConfigMap().get(getDefaultInstanceName());

        if (result == null) {
            result = createInstance(securityServiceConfig,
                                    getDefaultInstanceName(), CLASSNAME, false, null);
        }

        return result;
    }

    public static AuditModuleConfig
    createInstance(
            final SecurityServiceConfig securityServiceConfig,
            final String name,
            final String classname,
            final boolean enabled,
            final Map<String, String> optional) {
        return securityServiceConfig.createAuditModuleConfig(
                name, CLASSNAME, enabled, null);
    }


    protected Container
    getProgenyContainer() {
        return getConfigConfig().getSecurityServiceConfig();
    }

    protected String
    getProgenyJ2EEType() {
        return XTypes.AUDIT_MODULE_CONFIG;
    }


    protected void
    removeProgeny(final String name) {
        getConfigConfig().getSecurityServiceConfig().removeAuditModuleConfig(name);
    }

    protected final AMXConfig
    createProgeny(
            final String name,
            final Map<String, String> options) {
        return getConfigConfig().getSecurityServiceConfig().createAuditModuleConfig(name, CLASSNAME, false, options);
    }
}


