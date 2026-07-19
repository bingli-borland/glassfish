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


package com.sun.enterprise.configapi.tests;

import com.sun.enterprise.config.serverbeans.Cluster;
import com.sun.enterprise.config.serverbeans.Server;
import com.astra.enterprise.config.support.AnLingXinDocument;
import org.glassfish.hk2.api.ActiveDescriptor;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.utilities.BuilderHelper;
import org.glassfish.hk2.utilities.ServiceLocatorUtilities;
import org.jvnet.hk2.config.DomDocument;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import com.astra.enterprise.api.admin.ServerEnvironment;

/**
 * User: Jerome Dochez
 * Date: Mar 25, 2008
 * Time: 12:38:30 PM
 */
public abstract class ConfigApiTest extends com.astra.enterprise.tests.utils.ConfigApiTest {
	
    @Override
    public DomDocument getDocument(ServiceLocator habitat) {
        DomDocument doc = habitat.getService(AnLingXinDocument.class);
        if (doc==null) {
            return new AnLingXinDocument(habitat, Executors.newCachedThreadPool(new ThreadFactory() {

                        public Thread newThread(Runnable r) {
                            Thread t = Executors.defaultThreadFactory().newThread(r);
                            t.setDaemon(true);
                            return t;
                        }

                    }));
        }
        return doc;
    }
    
    @Override
    public void decorate(ServiceLocator habitat) {
        Server server = habitat.getService(Server.class, "server");
        if (server != null) {
            ActiveDescriptor<Server> serverDescriptor = BuilderHelper.createConstantDescriptor(server,
                    ServerEnvironment.DEFAULT_INSTANCE_NAME, Server.class);
            ServiceLocatorUtilities.addOneDescriptor(habitat, serverDescriptor);

            server.getConfig().addIndex(habitat, ServerEnvironment.DEFAULT_INSTANCE_NAME);
        
            Cluster c = server.getCluster();
            if (c != null) {
                ActiveDescriptor<Cluster> clusterDescriptor = BuilderHelper.createConstantDescriptor(c,
                        ServerEnvironment.DEFAULT_INSTANCE_NAME, Cluster.class);
                ServiceLocatorUtilities.addOneDescriptor(habitat, clusterDescriptor);
            }
        }
    }
}
