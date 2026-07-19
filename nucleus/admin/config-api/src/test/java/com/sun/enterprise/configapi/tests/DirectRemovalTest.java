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
import com.astra.enterprise.grizzly.config.dom.NetworkListeners;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.tests.utils.Utils;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.config.ConfigBean;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.TransactionFailure;

/**
 * User: Jerome Dochez
 * Date: Mar 27, 2008
 * Time: 3:18:57 PM
 */
public class DirectRemovalTest extends ConfigPersistence {

    ServiceLocator habitat = Utils.instance.getHabitat(this);

    /**
     * Returns the file name without the .xml extension to load the test configuration
     * from. By default, it's the name of the TestClass.
     *
     * @return the configuration file name
     */
    public String getFileName() {
        return "DomainTest";
    }

    @Override
    public ServiceLocator getBaseServiceLocator() {
        return habitat;
    }

    public void doTest() throws TransactionFailure {

        NetworkListeners listeners = habitat.getService(NetworkListeners.class);

        ConfigBean serviceBean = (ConfigBean) ConfigBean.unwrap(listeners);

        for (NetworkListener listener : listeners.getNetworkListener()) {
            if (listener.getName().endsWith("http-listener-1")) {
                ConfigSupport.deleteChild(serviceBean, (ConfigBean) ConfigBean.unwrap(listener));
                break;
            }
        }
    }

    public boolean assertResult(String s) {
        // we must not find it
        return !s.contains("id=\"http-listener-1\"");
    }
}
