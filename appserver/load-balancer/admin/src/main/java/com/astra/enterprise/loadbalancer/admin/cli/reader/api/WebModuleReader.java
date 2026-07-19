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


package com.astra.enterprise.loadbalancer.admin.cli.reader.api;

/**
 * Provides web module information relavant to Load balancer tier.
 *
 * @author Satish Viswanatham
 */
public interface WebModuleReader extends BaseReader {

    /**
     * Returns config context of this module
     *
     * @return String           context root for this web module
     */
    public String getContextRoot() throws LbReaderException;

    /**
     * Returns error url for this web module
     *
     * @return  String          This url acts as error page for this module
     */
    public String getErrorUrl() throws LbReaderException;

    /**
     * Returns load balancer enabled flag.
     *
     * @return @boolean         true, if enabled; false, if disabled in LB
     */
    public boolean getLbEnabled() throws LbReaderException;

    /**
     * Returns disable timeout for this module
     *
     * @return @String          value must be > 0
     */
    public String getDisableTimeoutInMinutes() throws LbReaderException;

    /**
     * Returns idempotent url patterns for this module.
     *
     * @return  IdempotentUrlPatternReader[]    list of idempotent url patterns
     */
    public IdempotentUrlPatternReader[] getIdempotentUrlPattern()
            throws LbReaderException;
}
