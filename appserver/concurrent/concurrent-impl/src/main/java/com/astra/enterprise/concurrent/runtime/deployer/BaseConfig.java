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


package com.astra.enterprise.concurrent.runtime.deployer;


import java.io.Serializable;

public abstract class BaseConfig implements Serializable {

    public int parseInt(String strValue, int defaultValue) {
        if (strValue != null) {
            try {
                int intValue = Integer.parseInt(strValue);
                return intValue;
            } catch (NumberFormatException e) {
                // ignore, just return default in this case
            }
        }
        return defaultValue;
    }

    public long parseLong(String strValue, long defaultValue) {
        if (strValue != null) {
            try {
                long longValue = Long.parseLong(strValue);
                return longValue;
            } catch (NumberFormatException e) {
                // ignore, just return default in this case
            }
        }
        return defaultValue;
    }

    public enum TYPE {
        MANAGED_EXECUTOR_SERVICE,
        MANAGED_SCHEDULED_EXECUTOR_SERVICE,
        MANAGED_THREAD_FACTORY,
        CONTEXT_SERVICE
    }

    protected String jndiName = null;
    protected String contextInfo = null;
    protected String contextInfoEnabled;

    public BaseConfig(String jndiName, String contextInfo, String contextInfoEnabled) {
        this.jndiName = jndiName;
        this.contextInfo = contextInfo;
        this.contextInfoEnabled = contextInfoEnabled;
    }

    public String getJndiName() {
        return jndiName;
    }

    public String getContextInfo() {
        return contextInfo;
    }

    public String getContextInfoEnabled() {
        return contextInfoEnabled;
    }

    abstract TYPE getType();
}
