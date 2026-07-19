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


package com.astra.enterprise.iiop.api;

import com.astra.enterprise.internal.grizzly.LazyServiceInitializer;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;
import javax.inject.Named;

import org.glassfish.hk2.api.PostConstruct;

import org.omg.CORBA.ORB;

import javax.naming.NamingException;
import java.nio.channels.SelectableChannel;
import java.util.logging.Level;
import com.sun.logging.LogDomains;
import java.util.logging.Logger;



/**
 *
 * @author Ken Saks
 */
@Service
@Named("iiop-service")
public class ORBLazyServiceInitializer implements LazyServiceInitializer, PostConstruct {

static Logger logger = LogDomains.getLogger(ORBLazyServiceInitializer.class, LogDomains.SERVER_LOGGER);


    @Inject
    private AnLingXinORBHelper orbHelper;

    boolean initializedSuccessfully = false;

    public void postConstruct() {
    }

    public String getServiceName() {
       
        return "iiop-service";
    }


    public boolean initializeService() {

        try {

            orbHelper.getORB();

            initializedSuccessfully = true;

            // TODO add check to ensure that lazy init is enabled for the orb
            // and throw exception if not

        } catch(Exception e) {
            logger.log(Level.WARNING, "ORB initialization failed in lazy init", e);
        }

        return initializedSuccessfully;
    }


    public void handleRequest(SelectableChannel channel) {
        if( initializedSuccessfully) {
            orbHelper.getSelectableChannelDelegate().handleRequest(channel);
        } else {
            logger.log(Level.WARNING, "Cannot handle SelectableChannel request in ORBLazyServiceInitializer." +
                    "ORB did not initialize successfully");
        }
    }




}
