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


package com.sun.enterprise.v3.admin.commands;

import com.sun.enterprise.config.serverbeans.Config;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.Target;

/**
 *
 * @author tjquinn
 */
public class CLIUtil {
    
    static Config updateConfigIfNeeded(final Config initConfig,
            final String target,
            final ServiceLocator locator) {
        Target targetUtil = locator.getService(Target.class);
        return updateConfigIfNeeded(initConfig, targetUtil, target);
        
    }
    
    static Config updateConfigIfNeeded(final Config initConfig,
            final Target targetUtil,
            final String target) {
        Config result = initConfig;
        Config newConfig = targetUtil.getConfig(target);
        if (newConfig!=null) {
            result = newConfig;
        }
        return result;
    }
    
}
