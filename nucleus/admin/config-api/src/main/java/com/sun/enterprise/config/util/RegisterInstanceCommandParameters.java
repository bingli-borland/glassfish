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


package com.sun.enterprise.config.util;

import java.util.Properties;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.CommandParameters;

/**
 * Parameters for the _register-instance command
 * 
 * @author Jennifer Chou
 */
public class RegisterInstanceCommandParameters implements CommandParameters {

    /* instance params */
    @Param(name = ParameterNames.OPERAND_NAME, primary = true)
    public String instanceName;
    @Param(name = ParameterNames.PARAM_CONFIG, optional = true)
    public String config;
    @Param(name = ParameterNames.PARAM_NODE, optional = true)
    public String node;
    @Param(name = ParameterNames.PARAM_CLUSTER, optional = true)
    public String clusterName;
    @Param(name = ParameterNames.PARAM_LBENABLED, optional = true)
    public String lbEnabled = null;

    public static class ParameterNames {
        public static final String OPERAND_NAME = "name";
        public static final String PARAM_LBENABLED = "lbenabled";
        public static final String PARAM_PORTBASE = "portbase";
        public static final String PARAM_NODE = "node";
        public static final String PARAM_CLUSTER = "cluster";
        public static final String PARAM_CONFIG = "config";
        public static final String PARAM_CHECKPORTS = "checkports";
    }


}
