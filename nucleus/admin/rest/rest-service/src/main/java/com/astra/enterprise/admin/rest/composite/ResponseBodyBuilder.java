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


package com.astra.enterprise.admin.rest.composite;

import com.astra.enterprise.admin.rest.model.ResponseBody;
import com.astra.enterprise.api.ActionReport;

/**
 *
 * @author jdlee
 */
public interface ResponseBodyBuilder {
    ResponseBody build(ActionReport report);
}
