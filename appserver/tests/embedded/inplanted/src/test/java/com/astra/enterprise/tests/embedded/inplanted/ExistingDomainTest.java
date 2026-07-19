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


package com.astra.enterprise.tests.embedded.inplanted;

import org.glassfish.hk2.api.ServiceHandle;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.embedded.*;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
import com.astra.enterprise.api.admin.*;
import com.astra.enterprise.api.container.Sniffer;
import com.astra.enterprise.tests.embedded.utils.EmbeddedServerUtils;
import org.junit.BeforeClass;
import org.junit.Assert;
import org.junit.Test;
import org.junit.AfterClass;

import java.io.File;
import java.util.Enumeration;
import java.util.Collection;
import java.lang.reflect.Method;

/**
 * Test embedded API with an existing domain.xml
 *
 * @author Jerome Dochez
 */
public class ExistingDomainTest {
    static Server server;

    @BeforeClass
    public static void setupServer() throws Exception {
        File serverLocation = EmbeddedServerUtils.getServerLocation();
        EmbeddedFileSystem.Builder efsb = new EmbeddedFileSystem.Builder();
        efsb.installRoot(serverLocation).instanceRoot(EmbeddedServerUtils.getDomainLocation(serverLocation));
        server = EmbeddedServerUtils.createServer(efsb.build());
    }

    @Test
    public void Test() throws Exception {

        ServiceLocator habitat = server.getHabitat();
        System.out.println("Process type is " + habitat.<ProcessEnvironment>getService(ProcessEnvironment.class).getProcessType());
        Collection<ServiceHandle<?>> listeners = habitat.getAllServiceHandles(com.astra.enterprise.grizzly.config.dom.NetworkListener.class);
        Assert.assertTrue(listeners.size()>1);
        for (ServiceHandle<?> s : listeners) {
            Object networkListener = s.getService();
            Method m = networkListener.getClass().getMethod("getPort");
            Assert.assertNotNull("Object returned does not implement getPort, is it a networkListener ?", m);
            String port = (String) m.invoke(networkListener);
            System.out.println("Network Listener " + port);
            Assert.assertNotNull("Got a null networkListener port", port);
        }
    }

    @AfterClass
    public static void shutdownServer() throws Exception {
        EmbeddedServerUtils.shutdownServer(server);
    }
    
}
