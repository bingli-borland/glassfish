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
import org.jvnet.hk2.config.ConfigBean;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.TransactionCallBack;
import org.jvnet.hk2.config.TransactionFailure;
import org.jvnet.hk2.config.WriteableView;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * User: Jerome Dochez
 * Date: Mar 28, 2008
 * Time: 4:23:31 PM
 */
public class TransactionCallBackTest extends ConfigPersistence {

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
        ConfigBean serviceBean = (ConfigBean) ConfigBean.unwrap(habitat.<NetworkListeners>getService(NetworkListeners.class));
        Map<String, String> configChanges = new HashMap<String, String>();
        configChanges.put("name", "funky-listener");

        ConfigSupport.createAndSet(serviceBean, NetworkListener.class, configChanges,
                new TransactionCallBack<WriteableView>() {
                    @SuppressWarnings({"unchecked"})
                    public void performOn(WriteableView param) throws TransactionFailure {
                        // if you know the type...
                        NetworkListener listener = param.getProxy(NetworkListener.class);
                        listener.setName("Aleksey");
                        // if you don't know the type
                        Method m;
                        try {
                            m = param.getProxyType().getMethod("setAddress", String.class);
                            m.invoke(param.getProxy(param.getProxyType()), "localhost");
                        } catch (NoSuchMethodException e) {
                            throw new TransactionFailure("Cannot find getProperty method", e);
                        } catch (IllegalAccessException e) {
                            throw new TransactionFailure("Cannot call getProperty method", e);
                        } catch (InvocationTargetException e) {
                            throw new TransactionFailure("Cannot call getProperty method", e);
                        }
                    }
                });
    }

    public boolean assertResult(String s) {
        return s.contains("Aleksey") && s.contains("localhost");
    }    
}
