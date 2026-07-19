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
import com.astra.enterprise.tests.embedded.utils.EmbeddedServerUtils;
import org.junit.BeforeClass;
import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.util.Collection;
import java.lang.reflect.Method;

/**
 * @author Jerome Dochez
 */
public class ExistingConfigurationTest {

    @Test
    public void setupServer() throws Exception {

        Server server=null;
        Port port = null;

        File f = EmbeddedServerUtils.getServerLocation();
        try {
            EmbeddedFileSystem.Builder efsb = new EmbeddedFileSystem.Builder();
            efsb.installRoot(f);
            // find the domain root.
            f = EmbeddedServerUtils.getDomainLocation(f);
            f = new File(f, "config");
            f = new File(f, "domain.xml");
            Assert.assertTrue(f.exists());
            efsb.configurationFile(f, true);
            server = EmbeddedServerUtils.createServer(efsb.build());

            ServiceLocator habitat = server.getHabitat();
            Collection<ServiceHandle<?>> vss = habitat.getAllServiceHandles(com.sun.enterprise.config.serverbeans.VirtualServer.class);
            Assert.assertTrue(vss.size()>0);
            for (ServiceHandle<?> vs : vss ) {
                Object virtualServer = vs.getService();
                Method m = virtualServer.getClass().getMethod("getId");
                Assert.assertNotNull("Object returned does not implement getId, is it a virtual server ?", m);
                String id = (String) m.invoke(virtualServer);
                System.out.println("Virtual Server " + id);
                Assert.assertNotNull("Got a null virtual server ID", id);
            }
            Collection<ServiceHandle<?>> nls = habitat.getAllServiceHandles(com.astra.enterprise.grizzly.config.dom.NetworkListener.class);
            Assert.assertTrue(nls.size()>1);
            for (ServiceHandle<?> nl : nls) {
                Object networkListener = nl.getService();
                Method m = networkListener.getClass().getMethod("getPort");
                Assert.assertNotNull("Object returned does not implement getPort, is it a networkListener ?", m);
                String p = (String) m.invoke(networkListener);
                System.out.println("Network Listener " + p);
                Assert.assertNotNull("Got a null networkListener port", p);
            }
            server.start();
            port = server.createPort(8758);
        } catch(Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (port!=null) {
                port.close();
            }
            EmbeddedServerUtils.shutdownServer(server);
        }
    }
}
