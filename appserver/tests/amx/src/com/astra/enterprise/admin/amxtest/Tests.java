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


package com.astra.enterprise.admin.amxtest;


import com.sun.appserv.management.util.misc.TypeCast;
import com.astra.enterprise.admin.amxtest.base.*;
import com.astra.enterprise.admin.amxtest.client.MiscTest;
import com.astra.enterprise.admin.amxtest.client.PerformanceTest;
import com.astra.enterprise.admin.amxtest.client.ProxyFactoryTest;
import com.astra.enterprise.admin.amxtest.client.ProxyTest;
import com.astra.enterprise.admin.amxtest.config.*;
import com.astra.enterprise.admin.amxtest.ext.logging.LoggingHelperTest;
import com.astra.enterprise.admin.amxtest.ext.logging.LoggingTest;
import com.astra.enterprise.admin.amxtest.ext.logging.StatefulLoggingHelperTest;
import com.astra.enterprise.admin.amxtest.helper.RefHelperTest;
import com.astra.enterprise.admin.amxtest.j2ee.J2EETest;
import com.astra.enterprise.admin.amxtest.j2ee.ServletTest;
import com.astra.enterprise.admin.amxtest.monitor.CallFlowMonitorTest;
import com.astra.enterprise.admin.amxtest.monitor.JMXMonitorMgrTest;
import com.astra.enterprise.admin.amxtest.monitor.MonitorTest;
import com.astra.enterprise.admin.amxtest.support.CoverageInfoTest;

import java.util.ArrayList;
import java.util.List;


/**
 <b>The place</b> to put list any new test; the official list
 of tests.  The file amxtest.classes is also used, but since
 it may be inadvertantly modified, this is the official list
 of tests.
 */
public class Tests {
    private Tests() {}

    private static final Class<junit.framework.TestCase>[] TestClasses =
            TypeCast.asArray(new Class[]
            {
                TestTemplateTest.class, // ensure that the template one works OK, too!

                // these tests are standalone and do not require a
                // server connection
                CoverageInfoTest.class,

                //  Tests that follow require a server connection
                //AppserverConnectionSourceTest.class,
                RunMeFirstTest.class,

                ProxyTest.class,
                ProxyFactoryTest.class,
                AMXTest.class,
                GetSetAttributeTest.class,
                ContainerTest.class,
                GenericTest.class,
                PropertiesAccessTest.class,
                SystemPropertiesAccessTest.class,

                LoggingTest.class,
                LoggingHelperTest.class,
                StatefulLoggingHelperTest.class,

                DomainRootTest.class,
                UploadDownloadMgrTest.class,
                BulkAccessTest.class,
                QueryMgrTest.class,
                NotificationEmitterServiceTest.class,
                NotificationServiceMgrTest.class,
                NotificationServiceTest.class,
                MiscTest.class,

                MonitorTest.class,
                JMXMonitorMgrTest.class,

                J2EETest.class,
                ServletTest.class,

                DanglingRefsTest.class,
                ConfigRunMeFirstTest.class,
                DescriptionTest.class,
                EnabledTest.class,
                LibrariesTest.class,
                RefHelperTest.class,
                ListenerTest.class,
                DomainConfigTest.class,
                ConfigConfigTest.class,
                SecurityServiceConfigTest.class,
                MessageSecurityConfigTest.class,
                StandaloneServerConfigTest.class,
                ClusteredServerConfigTest.class,
                NodeAgentConfigTest.class,
                CustomMBeanConfigTest.class,
                ReferencesTest.class,
                HTTPServiceConfigTest.class,
                HTTPListenerConfigTest.class,
                ClusterConfigTest.class,
                SSLConfigTest.class,
                JMXConnectorConfigTest.class,
                IIOPListenerConfigTest.class,
                HTTPListenerConfigTest.class,
                AuditModuleConfigTest.class,
                AuthRealmConfigTest.class,
                JavaConfigTest.class,
                ProfilerConfigTest.class,
                VirtualServerConfigTest.class,
                JACCProviderConfigTest.class,
                AdminObjectResourceConfigTest.class,
                JDBCResourceConfigTest.class,
                MailResourceConfigTest.class,
                ConnectorConnectionPoolConfigTest.class,
                JDBCConnectionPoolConfigTest.class,
                PersistenceManagerFactoryResourceConfigTest.class,
                JNDIResourceConfigTest.class,
                ThreadPoolConfigTest.class,
                LBTest.class,
                SecurityMapConfigTest.class,
                ConnectorConnectionPoolConfigTest.class,
                ResourceAdapterConfigTest.class,
                CustomResourceConfigTest.class,
                ConnectorServiceConfigTest.class,
                DiagnosticServiceConfigTest.class,

                PerformanceTest.class,
                CallFlowMonitorTest.class,
                RunMeLastTest.class,
            });

    public static List<Class<junit.framework.TestCase>>
    getTestClasses() {
        final List<Class<junit.framework.TestCase>> classes =
                new ArrayList<Class<junit.framework.TestCase>>();

        for (int i = 0; i < TestClasses.length; ++i) {
            final Class<junit.framework.TestCase> testClass = TestClasses[i];

            classes.add(testClass);
        }

        return (classes);
    }

};

