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


package com.astra.enterprise.concurrent.config;

import com.sun.enterprise.config.modularity.ConfigBeanInstaller;
import com.sun.enterprise.config.modularity.annotation.CustomConfiguration;
import com.sun.enterprise.config.serverbeans.BindableResource;
import com.sun.enterprise.config.serverbeans.Resource;
import com.sun.enterprise.config.serverbeans.customvalidators.ReferenceConstraint;
import com.astra.enterprise.admin.cli.resources.ResourceConfigCreator;
import com.astra.enterprise.api.admin.RestRedirect;
import com.astra.enterprise.api.admin.RestRedirects;
import com.astra.enterprise.admin.cli.resources.UniqueResourceNameConstraint;
import org.glassfish.hk2.runlevel.RunLevel;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.*;
import com.astra.enterprise.resourcebase.resources.ResourceTypeOrder;
import com.astra.enterprise.resourcebase.resources.ResourceDeploymentOrder;

import javax.validation.Payload;

/**
 * Concurrency context service resource definition
 */

@Configured
@ResourceConfigCreator(commandName="create-context-service")
@RestRedirects({
 @RestRedirect(opType = RestRedirect.OpType.POST, commandName = "create-context-service"),
 @RestRedirect(opType = RestRedirect.OpType.DELETE, commandName = "delete-context-service")
})
@ResourceTypeOrder(deploymentOrder=ResourceDeploymentOrder.CONTEXT_SERVICE)
@ReferenceConstraint(skipDuringCreation=true, payload=ContextService.class)
@UniqueResourceNameConstraint(message="{resourcename.isnot.unique}", payload=ContextService.class)
@CustomConfiguration(baseConfigurationFileName = "context-service-conf.xml")
public interface ContextService extends ConfigBeanProxy, Resource,
        BindableResource, ConcurrencyResource, Payload  {

    @DuckTyped
    String getIdentity();

    class Duck {
        public static String getIdentity(ContextService resource){
            return resource.getJndiName();
        }
    }

    @Service
    public  class  ContextServiceConfigActivator extends ConfigBeanInstaller{

    }
}
