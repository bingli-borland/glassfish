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


package com.sun.enterprise.configapi.tests.cluster;

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Server;
import com.sun.enterprise.config.serverbeans.Cluster;
import com.sun.enterprise.configapi.tests.ConfigApiTest;

import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.tests.utils.Utils;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

/**
 * Test a number of cluster related {@link org.jvnet.hk2.config.DuckTyped}
 * methods implementation
 *
 * @author Jerome Dochez 
 */
public class DuckMethodsTest extends ConfigApiTest {
    ServiceLocator habitat;

    public String getFileName() {
        return "ClusterDomain";
    }

    @Before
    public void setup() {
        habitat = Utils.instance.getHabitat(this);        
    }


    @Test
    public void getClusterFromServerTest() {
        Domain d = habitat.getService(Domain.class);
        Server server = d.getServerNamed("server");
        assertTrue(server!=null);
        Cluster cluster = server.getCluster();
        System.out.println("Cluster name is " + cluster.getName());
    }
}
