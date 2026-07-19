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


package com.astra.enterprise.persistence.jpa.schemageneration;

import com.sun.enterprise.deployment.PersistenceUnitDescriptor;
import com.astra.enterprise.api.deployment.DeploymentContext;

import java.util.Map;

/**
 * Processor for schema generation
 * @author Mitesh Meswani
 */
public interface SchemaGenerationProcessor {

    /**
     * initialize the processor
     */
    void init(PersistenceUnitDescriptor pud, DeploymentContext deploymentContext);

    /**
     * @return overrides that will be supplied to EMF creation for schema generation
     */
    Map<String, Object> getOverridesForSchemaGeneration();

    /**
     @return overrides that will be supplied to EMF creation for suppressing schema generation
     */
    Map<String,Object> getOverridesForSuppressingSchemaGeneration();

    /**
     * @return whether ddl needs to be executed by container
     */
    boolean isContainerDDLExecutionRequired();

    /**
     * Execute create DDL statements
     */
    void executeCreateDDL();

}
