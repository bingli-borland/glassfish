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


package com.sun.enterprise.server.logging.commands;

import com.sun.enterprise.config.serverbeans.Cluster;
import com.sun.enterprise.config.serverbeans.Config;
import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Server;
import com.sun.enterprise.util.SystemPropertyConstants;

/**
 * @author sanshriv
 *
 */
final class TargetInfo {

    private boolean isDas = false;
    
    private String configName = null;
    
    public TargetInfo(Domain domain, String target) {
        
        Server dasServer = domain.getServerNamed(
                SystemPropertyConstants.DAS_SERVER_NAME);
        
        if (target != null && target.equals(SystemPropertyConstants.DAS_SERVER_NAME)) {
            isDas = true;
        } else if (dasServer != null && dasServer.getConfigRef().equals(target)) {
            isDas = true;
        } else {
            Config config = domain.getConfigNamed(target);
            if (config != null) {
                configName = target;
            } else {
                Server targetServer = domain.getServerNamed(target);
                if (targetServer != null) {
                    if (!targetServer.isDas()) {
                        configName = targetServer.getConfigRef();
                        Cluster clusterForInstance = targetServer.getCluster();
                        if (clusterForInstance != null) {
                            configName = clusterForInstance.getConfigRef();
                        }
                    }
                } else {
                    com.sun.enterprise.config.serverbeans.Cluster cluster = domain.getClusterNamed(target);
                    if (cluster != null) {
                        configName = cluster.getConfigRef();
                    } 
                }
            }                    
        }        
    }

    /**
     * @return the isDas
     */
    boolean isDas() {
        return isDas;
    }

    /**
     * @return the configName
     */
    String getConfigName() {
        return configName;
    }
    
}
