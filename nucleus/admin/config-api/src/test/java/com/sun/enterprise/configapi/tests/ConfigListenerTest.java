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

import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.hk2.api.DynamicConfiguration;
import org.glassfish.hk2.api.DynamicConfigurationService;
import org.glassfish.hk2.api.ServiceHandle;
import org.glassfish.hk2.api.ServiceLocator;

import com.astra.enterprise.config.support.ConfigConfigBeanListener;
import com.astra.enterprise.tests.utils.Utils;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.ObservableBean;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;
import org.jvnet.hk2.config.Transactions;

import com.sun.enterprise.config.serverbeans.Config;

/**
 * Simple ConfigListener tests
 */
public class ConfigListenerTest extends ConfigApiTest {

    ServiceLocator habitat;

    @Override
    public String getFileName() {
        return "DomainTest";
    }

    @Before
    public void setup() {
        habitat = Utils.instance.getHabitat(this);
        
        // make sure the ConfigConfigListener exists
        ServiceHandle<ConfigConfigBeanListener> i = habitat.getServiceHandle(ConfigConfigBeanListener.class);
        ConfigConfigBeanListener ccbl = i.getService();
        assertTrue(ccbl != null);
    }
    
    private HttpListenerContainer registerAndCreateHttpListenerContainer(ServiceLocator locator) {
        HttpListenerContainer retVal = locator.getService(HttpListenerContainer.class);
        if (retVal != null) return retVal;
        
        DynamicConfigurationService dcs = locator.getService(DynamicConfigurationService.class);
        Assert.assertNotNull(dcs);
        
        DynamicConfiguration config = dcs.createDynamicConfiguration();
        
        config.addActiveDescriptor(HttpListenerContainer.class);
        
        config.commit();
        
        return locator.getService(HttpListenerContainer.class);
    }


    @Test
    public void changedTest() throws TransactionFailure {

        Transactions transactions = getHabitat().getService(Transactions.class);

        HttpListenerContainer container = registerAndCreateHttpListenerContainer(habitat);

        ConfigSupport.apply(new SingleConfigCode<NetworkListener>() {

            @Override
            public Object run(NetworkListener param) {
                param.setPort("8989");
                return null;
            }
        }, container.httpListener);

        transactions.waitForDrain();
        assertTrue(container.received);
        ObservableBean bean = (ObservableBean) ConfigSupport.getImpl(container.httpListener);
        bean.removeListener(container);

        // put back the right values in the domain to avoid test collisions
        ConfigSupport.apply(new SingleConfigCode<NetworkListener>() {

            @Override
            public Object run(NetworkListener param) {
                param.setPort("8080");
                return null;
            }
        }, container.httpListener);
    }

    @Test
    public void removeListenerTest() throws TransactionFailure {

        Transactions transactions = getHabitat().getService(Transactions.class);
        
        HttpListenerContainer container = registerAndCreateHttpListenerContainer(habitat);

        ObservableBean bean = (ObservableBean) ConfigSupport.getImpl(container.httpListener);
        bean.removeListener(container);

        ConfigSupport.apply(new SingleConfigCode<NetworkListener>() {

            @Override
            public Object run(NetworkListener param) {
                param.setPort("8989");
                return null;
            }
        }, container.httpListener);

        transactions.waitForDrain();
        assertFalse(container.received);

        // put back the right values in the domain to avoid test collisions        
        ConfigSupport.apply(new SingleConfigCode<NetworkListener>() {

            @Override
            public Object run(NetworkListener param) {
                param.setPort("8080");
                return null;
            }
        }, container.httpListener);
    }
}
