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


package com.astra.enterprise.deployment.common;

import com.sun.enterprise.config.serverbeans.Application;
import com.sun.enterprise.config.serverbeans.ApplicationConfig;
import com.sun.enterprise.config.serverbeans.Engine;
import com.sun.enterprise.config.serverbeans.Module;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 * During redeployment we preserve the application config information, if any,
 * that the administrator has defined for the application.  Then, during the
 * deploy part of redeployment we restore it.
 * 
 * This class encapsulates the dependencies on exactly how we store that 
 * information in the application properties in the deployment context.
 * 
 * @author tjquinn
 */
public class ApplicationConfigInfo {

    private final Map<String,Map<String,ApplicationConfig>> moduleToEngineToAppConfig;

    public ApplicationConfigInfo() {
        moduleToEngineToAppConfig = createNewMap();
    }

    public ApplicationConfigInfo(final Properties appProperties) {
        Object map =  
                appProperties.get(DeploymentProperties.APP_CONFIG);
        if (map == null) {
            moduleToEngineToAppConfig = createNewMap();
        } else {
            moduleToEngineToAppConfig = (Map<String, Map<String,ApplicationConfig>>) map;
        }
    }

    public ApplicationConfigInfo(final Application app) {

        moduleToEngineToAppConfig = createNewMap();
        if (app != null) {
            for (Module m : app.getModule()) {
                for (Engine e : m.getEngines()) {
                    put(m.getName(), e.getSniffer(), e.getApplicationConfig());
                }
            }
        }
    }

    private Map<String,Map<String,ApplicationConfig>> createNewMap() {
        return new HashMap<String,Map<String,ApplicationConfig>>();
    }
    
    public <T extends ApplicationConfig> T get(final String moduleName,
            final String engineName) {
        T result = null;
        Map<String,? extends ApplicationConfig> engineToAppConfig =
                moduleToEngineToAppConfig.get(moduleName);
        if (engineToAppConfig != null) {
            result = (T) engineToAppConfig.get(engineName);
        }
        return result;
    }

    public void  put(final String moduleName, final String engineName,
            final ApplicationConfig appConfig) {
        Map<String,ApplicationConfig> engineToAppConfig =
                moduleToEngineToAppConfig.get(moduleName);
        if (engineToAppConfig == null) {
            engineToAppConfig = new HashMap<String,ApplicationConfig>();
            moduleToEngineToAppConfig.put(moduleName, engineToAppConfig);
        }
        engineToAppConfig.put(engineName, appConfig);
    }

    public Set<String> moduleNames() {
        return moduleToEngineToAppConfig.keySet();
    }

    public Set<String> engineNames(final String moduleName) {
        return moduleToEngineToAppConfig.get(moduleName).keySet();
    }

    public void store(final Properties appProps) {
        appProps.put(DeploymentProperties.APP_CONFIG, moduleToEngineToAppConfig);
    }

}
