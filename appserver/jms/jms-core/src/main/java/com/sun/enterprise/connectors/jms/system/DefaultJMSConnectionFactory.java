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


package com.sun.enterprise.connectors.jms.system;

import javax.jms.ConnectionFactory;
import javax.naming.NamingException;
import com.astra.enterprise.api.naming.DefaultResourceProxy;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.naming.NamespacePrefixes;
import org.jvnet.hk2.annotations.Service;
import com.sun.appserv.connectors.internal.api.ConnectorConstants;
import com.sun.enterprise.connectors.ConnectorRuntime;

/**
 * Naming Object Proxy to handle the Default JMS Connection Factory.
 * Maps to a pre-configured jms connectionFactory, when binding for
 * a jms connectionFactory reference is absent in the @Resource annotation.
 *
 * @author David Zhao
 */
@Service
@NamespacePrefixes({DefaultJMSConnectionFactory.DEFAULT_CF})
public class DefaultJMSConnectionFactory implements NamedNamingObjectProxy, DefaultResourceProxy {
    static final String DEFAULT_CF = "java:comp/DefaultJMSConnectionFactory";
    static final String DEFAULT_CF_PHYS = "jms/__defaultConnectionFactory";
    private ConnectionFactory connectionFactory;
    private ConnectionFactory connectionFactoryPM;

    @Override
    public Object handle(String name) throws NamingException {
        ConnectionFactory cachedCF = null;
        boolean isCFPM = false;
        if (name != null && name.endsWith(ConnectorConstants.PM_JNDI_SUFFIX)) {
            cachedCF = connectionFactoryPM;
            isCFPM = true;
        } else {
            cachedCF = connectionFactory;
        }
        if(cachedCF == null) {
            javax.naming.Context ctx = new javax.naming.InitialContext();
            if (isCFPM) {
                ConnectorRuntime connectorRuntime = ConnectorRuntime.getRuntime();
                cachedCF = (ConnectionFactory) connectorRuntime.lookupPMResource(DEFAULT_CF_PHYS, false);
                connectionFactoryPM = cachedCF;
            } else {
                cachedCF = (ConnectionFactory) ctx.lookup(DEFAULT_CF_PHYS);
                connectionFactory = cachedCF;
            }
        }
        return cachedCF;
    }

    @Override
    public String getPhysicalName() {
        return DEFAULT_CF_PHYS;
    }

    @Override
    public String getLogicalName() {
        return DEFAULT_CF;
    }
}
