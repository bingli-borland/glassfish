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

import com.astra.enterprise.concurrent.config.ContextService;

/**
 * Contains configuration information for a ContextService object
 */
public class ContextServiceConfig extends BaseConfig {

    public ContextServiceConfig(ContextService config) {
        super(config.getJndiName(), config.getContextInfo(), config.getContextInfoEnabled());
    }

    public TYPE getType() {
        return TYPE.CONTEXT_SERVICE;
    }
}
