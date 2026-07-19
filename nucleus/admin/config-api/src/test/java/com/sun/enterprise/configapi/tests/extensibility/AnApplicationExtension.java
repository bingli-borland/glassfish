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


package com.sun.enterprise.configapi.tests.extensibility;

import com.sun.enterprise.config.serverbeans.ApplicationExtension;
import org.junit.Ignore;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;

/**
 * Simple configuration
 */
@Configured
public interface AnApplicationExtension extends ApplicationExtension {

    @Attribute
    String getSomeAttribute();
    void setSomeAttribute(String value);
}
