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


package com.sun.enterprise.naming.util;

import com.sun.enterprise.naming.spi.NamingObjectFactory;
import com.astra.enterprise.api.naming.NamingObjectProxy;
import org.jvnet.hk2.annotations.Service;

import javax.naming.Context;
import javax.naming.NamingException;
import java.io.*;

/**
 * <p>A naming object factory that is used by resource-references
 * of type JDBC/JMS/Connector/Mail so that Application Client
 * Container based lookup of these references will result in
 * the server returning the "Reference" instead of the actual
 * object since the actual object will not work in the application
 * client container.</p>
 * <p> By virtue of implementing NamingObjectProxy.InitializationNamingObjectProxy,
 * above requirement of returning "Reference" is achieved. Refer other
 * implementations like com.astra.enterprise.resourcebase.resources.api.ResourceProxy and
 * com.astra.enterprise.javaee.services.CommonResourceProxy</p>
 *
 */
@Service
public class JndiInitializationNamingObjectFactory implements NamingObjectFactory,
        NamingObjectProxy.InitializationNamingObjectProxy, Serializable{

    private String name;
    private String jndiName;
    private boolean cacheResult;

    private transient JndiNamingObjectFactory jndiNamingObjectFactory ;

    public JndiInitializationNamingObjectFactory() {
        //need a no-org constructor since it's serializable.
    }

    public JndiInitializationNamingObjectFactory(String name, String jndiName, boolean cacheResult) {
        this.name = name;
        this.jndiName = jndiName;
        this.cacheResult = cacheResult;
        //couldn't make JndiInitializationNamingObjectFactory simply extend JndiNaminObjectFactory
        //since serialization/de-serialization requires no-arg constructor for super classes too.
        jndiNamingObjectFactory = new JndiNamingObjectFactory(name, jndiName, cacheResult);
    }

    /**
     * @inheritDoc
     */
    public boolean isCreateResultCacheable() {
        return getJndiNamingObjectFactory().isCreateResultCacheable();
    }

    /**
     * re-construct JndiNamingObjectFactory in case it is null (due to de-serialization)
     * @return JndiNamingObjectFactory
     */
    private JndiNamingObjectFactory getJndiNamingObjectFactory() {

        if(jndiNamingObjectFactory == null){
            jndiNamingObjectFactory = new JndiNamingObjectFactory(name, jndiName, cacheResult);
        }
        return jndiNamingObjectFactory;
    }

    /**
     * @inheritDoc
     */
    public Object create(Context ic) throws NamingException {
        return  getJndiNamingObjectFactory().create(ic);
    }
}
