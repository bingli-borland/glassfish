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


package com.astra.enterprise.deployment.admin;

import java.io.File;
import java.util.Properties;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
import com.astra.enterprise.deployment.common.DeploymentProperties;

/**
 * Parameters for the remote instance deploy command, beyond the ones already
 * defined for the DAS DeployCommand.
 * 
 * @author Tim Quinn
 */
public class InstanceDeployCommandParameters extends DeployCommandParameters {

    @Param(name=ParameterNames.GENERATED_CONTENT, optional=true)
    public File generatedcontent = null;

    @Param(name=ParameterNames.APP_PROPS, separator=':')
    public Properties appprops = null;

    @Param(name=ParameterNames.PRESERVED_CONTEXTROOT, optional=true)
    public String preservedcontextroot = null;

    @Param(name=DeploymentProperties.PREVIOUS_VIRTUAL_SERVERS, separator=':', optional=true)
    public Properties previousVirtualServers = null;

    @Param(name=DeploymentProperties.PREVIOUS_ENABLED_ATTRIBUTES, separator=':', optional=true)
    public Properties previousEnabledAttributes = null;

    public static class ParameterNames {
        public static final String GENERATED_CONTENT = "generatedcontent";
        public static final String APP_PROPS = "appprops";
        public static final String PRESERVED_CONTEXTROOT = "preservedcontextroot";
    }


}
