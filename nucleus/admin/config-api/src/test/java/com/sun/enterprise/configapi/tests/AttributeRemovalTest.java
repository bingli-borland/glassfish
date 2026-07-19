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

import com.sun.enterprise.config.serverbeans.Server;
import org.junit.Test;
import org.junit.Before;
import org.jvnet.hk2.config.*;
import com.astra.enterprise.tests.utils.Utils;
import com.sun.enterprise.config.serverbeans.HttpService;
import com.sun.enterprise.config.serverbeans.VirtualServer;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.util.List;
import java.util.logging.Level;

/**
 * User: Jerome Dochez
 * Date: Jun 25, 2008
 * Time: 8:03:41 AM
 */
public class AttributeRemovalTest extends ConfigApiTest {

    public String getFileName() {
        return "DomainTest";
    }

    @Test
    public void removeAttributeTest() throws TransactionFailure {
        HttpService httpService = Utils.instance.getHabitat(this).getService(HttpService.class);
        VirtualServer vs = httpService.getVirtualServerByName("server");
        ConfigSupport.apply(new SingleConfigCode<VirtualServer>() {

            public Object run(VirtualServer param) throws PropertyVetoException, TransactionFailure {
                param.setDefaultWebModule("/context/bar");
                return null;
            }
        }, vs);

        // ensure it's here
        org.junit.Assert.assertNotNull(vs.getDefaultWebModule());

        ConfigSupport.apply(new SingleConfigCode<VirtualServer>() {

            public Object run(VirtualServer param) throws PropertyVetoException, TransactionFailure {
                param.setDefaultWebModule(null);
                return null;
            }
        }, vs);

        // ensure it's removed
        org.junit.Assert.assertNull(vs.getDefaultWebModule());
    }
    
    @Test(expected=PropertyVetoException.class)
    public void readOnlyRemovalTest() throws TransactionFailure , PropertyVetoException{
        Server server = getHabitat().getService(Server.class);
        logger.fine("config-ref is " + server.getConfigRef());
        try {
            server.setConfigRef(null);
        } catch (PropertyVetoException e) {
            if (logger.isLoggable(Level.FINE))
                e.printStackTrace();
            throw e;
        }
    }

    @Test
    public void deprecatedWrite() throws TransactionFailure {
        final Server server = getHabitat().getService(Server.class);
        final String value = server.getNodeRef();
        logger.fine("node-ref is " + server.getNodeRef());
        ConfigSupport.apply(new SingleConfigCode<Server>() {
            @Override
            public Object run(Server s) throws PropertyVetoException, TransactionFailure {
                s.setNodeAgentRef(value);
                return null;
            }
        }, server);
        logger.fine("node-agent-ref is " + server.getNodeAgentRef());
        // restore
        ConfigSupport.apply(new SingleConfigCode<Server>() {
            @Override
            public Object run(Server s) throws PropertyVetoException, TransactionFailure {
                s.setNodeAgentRef(null);
                return null;
            }
        }, server);
        logger.fine("after, node-agent-ref is " + server.getNodeAgentRef());

    }
    

}
