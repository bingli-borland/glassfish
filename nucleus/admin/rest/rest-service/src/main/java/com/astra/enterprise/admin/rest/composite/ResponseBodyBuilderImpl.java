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
import com.astra.enterprise.api.ActionReport.ExitCode;

/**
 * @author tmoreau
 */
public abstract class ResponseBodyBuilderImpl implements ResponseBodyBuilder {

    public ResponseBody build(ActionReport report) {
        ExitCode exitCode = report.getActionExitCode();
        if (ExitCode.SUCCESS.equals(exitCode)) {
            ResponseBody rb = success(report);
            rb.setIncludeResourceLinks(includeResourceLinks());
            return rb;
        }
        final ResponseBody responseBody = new ResponseBody(includeResourceLinks());
        if (ExitCode.WARNING.equals(exitCode)) {
            responseBody.addWarning(report.getMessage());
        } else {
            responseBody.addFailure(report.getMessage());
        }
        return responseBody;
    }

    abstract protected boolean includeResourceLinks();

    abstract protected ResponseBody success(final ActionReport report);
}

