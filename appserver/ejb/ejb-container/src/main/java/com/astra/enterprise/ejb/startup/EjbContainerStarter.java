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


package com.astra.enterprise.ejb.startup;

import com.sun.ejb.containers.EjbContainerUtil;
import com.astra.enterprise.api.container.Container;
import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;
import org.glassfish.hk2.api.PreDestroy;


/**
 * Ejb container service
 *
 * @author Mahesh Kannan
 */
@Service(name="com.astra.enterprise.ejb.startup.EjbContainerStarter")
public class EjbContainerStarter
    implements Container, PostConstruct, PreDestroy {

    /**
     * Initializes EjbContainerUtilImpl instance with this injection so that
     * its instance is available to subsequent request, e.g., with
     * EjbContainerUtilImpl.getInstance().
     */
    @Inject
    EjbContainerUtil ejbContainerUtilImpl;

    public void postConstruct() {
    }    
    
    public void preDestroy() {
        if (ejbContainerUtilImpl instanceof PreDestroy) {
            ((PreDestroy)ejbContainerUtilImpl).preDestroy();
        }
    }

    public String getName() {
        return "EjbContainer";
    }

    public Class<? extends com.astra.enterprise.api.deployment.Deployer> getDeployer() {
        return EjbDeployer.class;
    }
}
