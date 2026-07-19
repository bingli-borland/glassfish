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
 * Provides idempotent url pattern information relavant to Load balancer tier.
 *
 * @author Satish Viswanatham
 */
public interface IdempotentUrlPatternReader extends BaseReader {

    /**
     * Returns a regular expression containing an url or url pattern.
     *
     * @return String           an url and regural expression matching multiple
     *                          urls
     */
    public String getUrlPattern() throws LbReaderException;

    /**
     * Number of retries, when an idempotent request fails.
     *
     * @return String           value must be > 0.
     */
    public String getNoOfRetries() throws LbReaderException;
}
