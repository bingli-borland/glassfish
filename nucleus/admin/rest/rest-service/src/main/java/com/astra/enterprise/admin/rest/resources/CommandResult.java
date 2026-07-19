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


package com.astra.enterprise.admin.rest.resources;

import java.util.Map;
import java.util.Properties;
import com.astra.enterprise.admin.rest.composite.RestModel;

/**
 *
 * @author jdlee
 */
public interface CommandResult extends RestModel {
    String getMessage();
    void setMessage(String message);

    Properties getProperties();
    void setProperties(Properties props);

    Map<String, Object> getExtraProperties();
    void setExtraProperties(Map<String, Object> props);
}
