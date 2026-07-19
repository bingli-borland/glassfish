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


package com.sun.enterprise.v3.admin;

import com.astra.enterprise.api.ActionReport;
import org.glassfish.grizzly.http.util.HttpStatus;

/** Inform, that HttpCommandExecution has problem. Must change status code.
 *
 * @author mmares
 */
public class ProcessHttpCommandRequestException extends Exception {
    
    private ActionReport report;
    private HttpStatus responseStatus = HttpStatus.OK_200;

    /**
     * Constructs an instance of
     * <code>InvalidPreconditionException</code> with the specified detail
     * message.
     *
     * @param report Report with result
     */
    public ProcessHttpCommandRequestException(ActionReport report) {
        this(report, null);
    }
    
    /**
     * Constructs an instance of
     * <code>InvalidPreconditionException</code> with the specified detail
     * message.
     *
     * @param responseStatus HttpResponse status code
     */
    public ProcessHttpCommandRequestException(HttpStatus responseStatus) {
        this(null, responseStatus);
    }
    
    /**
     * Constructs an instance of
     * <code>InvalidPreconditionException</code> with the specified detail
     * message.
     *
     * @param report Report with result
     * @param responseStatus HttpResponse status code
     */
    public ProcessHttpCommandRequestException(ActionReport report, HttpStatus responseStatus) {
        super();
        this.report = report;
        if (responseStatus != null) {
            this.responseStatus = responseStatus;
        }
    }

    public ActionReport getReport() {
        return report;
    }

    public HttpStatus getResponseStatus() {
        return responseStatus;
    }
    
    
}
