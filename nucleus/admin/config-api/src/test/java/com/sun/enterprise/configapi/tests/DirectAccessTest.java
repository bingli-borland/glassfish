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

import com.sun.enterprise.config.serverbeans.JavaConfig;
import com.astra.enterprise.grizzly.config.dom.Http;
import com.astra.enterprise.grizzly.config.dom.NetworkConfig;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.tests.utils.Utils;
import org.jvnet.hk2.config.ConfigBean;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.TransactionFailure;

import java.util.HashMap;
import java.util.Map;

/**
 * User: Jerome Dochez
 * Date: Mar 12, 2008
 * Time: 8:50:42 PM
 */
public class DirectAccessTest extends ConfigPersistence {
    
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
        
    @Override
    public ServiceLocator getHabitat() {
    	return getBaseServiceLocator();
    }
    
    public void doTest() throws TransactionFailure {
        NetworkConfig networkConfig = habitat.getService(NetworkConfig.class);
        final NetworkListener listener = networkConfig.getNetworkListeners()
            .getNetworkListener().get(0);
        final Http http = listener.findHttpProtocol().getHttp();
        ConfigBean config = (ConfigBean) ConfigBean.unwrap(http.getFileCache());
        ConfigBean config2 = (ConfigBean) ConfigBean.unwrap(http);
        Map<ConfigBean, Map<String, String>> changes = new HashMap<ConfigBean, Map<String, String>>();
        Map<String, String> configChanges = new HashMap<String, String>();
        configChanges.put("max-age-seconds", "12543");
        configChanges.put("max-cache-size-bytes", "1200");
        Map<String, String> config2Changes = new HashMap<String, String>();
        config2Changes.put("version", "12351");
        changes.put(config, configChanges);
        changes.put(config2, config2Changes);

        JavaConfig javaConfig = habitat.getService(JavaConfig.class);
        ConfigBean javaConfigBean = (ConfigBean) ConfigBean.unwrap(javaConfig);
        Map<String, String> javaConfigChanges = new HashMap<String, String>();
        javaConfigChanges.put("jvm-options", "-XFooBar=false");
        changes.put(javaConfigBean, javaConfigChanges);

        getHabitat().<ConfigSupport>getService(ConfigSupport.class).apply(changes);
    }

    public boolean assertResult(String s) {
        return s.contains("max-age-seconds=\"12543\"")
            && s.contains("version=\"12351\"")
            && s.contains("-XFooBar=false");
    }
}
