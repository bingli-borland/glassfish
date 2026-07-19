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


package com.astra.enterprise.javaee.services;

import com.sun.appserv.connectors.internal.api.ConnectorsUtil;
import com.sun.enterprise.deployment.ResourceDescriptor;
import org.glassfish.hk2.api.PerLookup;
import com.astra.enterprise.internal.api.Globals;
import org.jvnet.hk2.annotations.Service;
import javax.naming.Context;
import javax.naming.NamingException;

@Service
@PerLookup
public class JMSCFResourcePMProxy extends CommonResourceProxy {

    @Override
    public synchronized Object create(Context ic) throws NamingException {
        if (actualResourceName == null) {
            boolean wasDeployed = false;
            try {
                if (ic.lookup(desc.getName()) != null)
                    wasDeployed = true;
            } catch (NamingException ne) {}

            if (!wasDeployed) {
                try {
                    if (serviceLocator == null) {
                        serviceLocator = Globals.getDefaultHabitat();
                        if (serviceLocator == null) {
                            throw new NamingException("Unable to create resource " +
                                    "[" + desc.getName() + " ] as habitat is null");
                        }
                    }
                    getResourceDeployer(desc).deployResource(desc);
                } catch (Exception e) {
                    NamingException ne = new NamingException("Unable to create resource [" + desc.getName() + " ]");
                    ne.initCause(e);
                    throw ne;
                }
            }
            // append __PM suffix to jndi name
            actualResourceName = ConnectorsUtil.deriveResourceName
                    (desc.getResourceId(), ConnectorsUtil.getPMJndiName(desc.getName()), desc.getResourceType());
        }
        return ic.lookup(actualResourceName);
    }
}
