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


package com.astra.enterprise.concurrent.admin;

import com.sun.enterprise.config.serverbeans.Resources;
import com.sun.enterprise.config.serverbeans.ServerTags;
import com.astra.enterprise.concurrent.config.ManagedExecutorServiceBase;
import com.astra.enterprise.concurrent.config.ManagedScheduledExecutorService;
import com.astra.enterprise.api.I18n;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfiguredBy;
import org.jvnet.hk2.config.TransactionFailure;

import java.beans.PropertyVetoException;
import java.util.Properties;

/**
 *
 * The managed scheduled executor service manager allows you to create and 
 * delete the managed-scheduled-executor-service config element
 */
@Service (name=ServerTags.MANAGED_SCHEDULED_EXECUTOR_SERVICE)
@I18n("managed.executor.scheduled.service.manager")
@ConfiguredBy(Resources.class)
public class ManagedScheduledExecutorServiceManager extends ManagedExecutorServiceBaseManager {

    public String getResourceType () {
        return ServerTags.MANAGED_SCHEDULED_EXECUTOR_SERVICE;
    }

    protected ManagedExecutorServiceBase createConfigBean(Resources param, Properties properties) throws PropertyVetoException, TransactionFailure {
        ManagedScheduledExecutorService managedExecutorService = param.createChild(ManagedScheduledExecutorService.class);
        setAttributesOnConfigBean(managedExecutorService, properties);
        return managedExecutorService;
    }
}
