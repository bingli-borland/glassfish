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


package com.sun.enterprise.config.serverbeans;

import java.util.List;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.DuckTyped;
import org.jvnet.hk2.config.Element;

/**
 *
 * @author Tim Quinn
 */
@Configured
public interface AppTenants extends ConfigBeanProxy {

    @Element
    List<AppTenant> getAppTenant();

    @DuckTyped
    AppTenant getAppTenant(String tenant);

    class Duck {
        public static AppTenant getAppTenant(final AppTenants instance, final String tenant) {
            for (AppTenant candidate : instance.getAppTenant()) {
                if (candidate.getTenant().equals(tenant)) {
                    return candidate;
                }
            }
            return null;
        }
    }
}
