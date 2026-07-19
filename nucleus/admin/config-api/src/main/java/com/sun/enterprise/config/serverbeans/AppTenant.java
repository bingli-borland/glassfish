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


package com.sun.enterprise.config.serverbeans;

import java.beans.PropertyVetoException;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.types.Property;
import org.jvnet.hk2.config.types.PropertyBag;
import org.jvnet.hk2.config.DuckTyped;

import java.util.Properties;

/**
 * Records information about a tenant provisioned for a given application.
 *
 * @author Tim Quinn
 */
@Configured
public interface AppTenant extends ConfigBeanProxy {

    @Attribute
    String getTenant();

    void setTenant(String value) throws PropertyVetoException;

    @Attribute
    String getContextRoot();

    void setContextRoot(String value) throws PropertyVetoException;

    @DuckTyped
    Properties getDeployProperties();

    class Duck {
        public static Properties getDeployProperties(AppTenant instance) {
            Properties deploymentProps = new Properties();
            if (instance.getContextRoot() != null) {
                deploymentProps.setProperty(ServerTags.CONTEXT_ROOT,
                    instance.getContextRoot());
            }
            return deploymentProps;
        }
    }
}
