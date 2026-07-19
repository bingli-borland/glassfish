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


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.config.AdminServiceConfig;
import com.sun.appserv.management.config.ConfigConfig;
import com.sun.appserv.management.config.DomainConfig;
import com.sun.appserv.management.config.SecurityServiceConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;


/**
 This test should normally be run before the generic tests
 so that it can set up default items for many of the config elements
 so that the generic tests will actually test them. Otherwise,
 when the generic tests are run, they won't see any instances
 of many of the AMXConfig MBeans.
 <p/>
 If there are errors doing this, disable this test in amxtest.classes,
 fix the error in the specific place it's occurring, then re-enabled
 this test.
 */
public final class ConfigRunMeFirstTest
        extends AMXTestBase {
    public ConfigRunMeFirstTest() {
    }

    private void
    setupConfig() {
        final DomainConfig dc = getDomainConfig();
        final ConfigConfig cc = getConfigConfig();
        final SecurityServiceConfig ss = cc.getSecurityServiceConfig();
        final AdminServiceConfig as = cc.getAdminServiceConfig();

        AuditModuleConfigTest.ensureDefaultInstance(ss);

        AuthRealmConfigTest.ensureDefaultInstance(ss);

        ConnectorConnectionPoolConfigTest.ensureDefaultInstance(dc);

        JMXConnectorConfigTest.ensureDefaultInstance(as);

        ResourceAdapterConfigTest.ensureDefaultInstance(dc);

        AdminObjectResourceConfigTest.ensureDefaultInstance(dc);

        JDBCConnectionPoolConfigTest.ensureDefaultInstance(dc);

        JDBCResourceConfigTest.ensureDefaultInstance(dc);

        JNDIResourceConfigTest.ensureDefaultInstance(dc);

        ConnectorResourceConfigTest.ensureDefaultInstance(dc);

        CustomMBeanConfigTest.ensureDefaultInstance(dc);

        JACCProviderConfigTest.ensureDefaultInstance(ss);

        MailResourceConfigTest.ensureDefaultInstance(dc);

        ThreadPoolConfigTest.ensureDefaultInstance(cc);

        PersistenceManagerFactoryResourceConfigTest.ensureDefaultInstance(dc);

        CustomResourceConfigTest.ensureDefaultInstance(dc);

        ProfilerConfigTest.ensureDefaultInstance(cc.getJavaConfig());
    }

    public void
    testSetup() {
        if (checkNotOffline("testIllegalCreate")) {
            setupConfig();
        }
    }
}














