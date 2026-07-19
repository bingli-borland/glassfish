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


package com.astra.enterprise.batch.spi.impl;

import com.astra.enterprise.api.admin.config.ConfigExtension;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;

/**
 * @author Mahesh Kannan
 *
 */
@Configured
public interface BatchRuntimeConfiguration
    extends ConfigBeanProxy, ConfigExtension {

    @Attribute
    String getDataSourceLookupName();

    @Attribute(defaultValue = "concurrent/__defaultManagedExecutorService")
    String getExecutorServiceLookupName();

    @Attribute
    String getJobRepositoryDatabaseSchemaName();

    public void setDataSourceLookupName(String value);

    public void setExecutorServiceLookupName(String value);

    public void setJobRepositoryDatabaseSchemaName(String schemaName);
}

