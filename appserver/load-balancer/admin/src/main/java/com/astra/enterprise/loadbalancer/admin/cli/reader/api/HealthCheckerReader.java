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
 * Provides health checker information relavant to Load balancer tier.
 *
 * @author Satish Viswanatham
 */
public interface HealthCheckerReader extends BaseReader {

    /**
     * Return health checker url
     *
     * @return String           health checker url, it shoudld conform to
     *                          RFC 2396. java.net.URI.resolve(url) shoudl
     *                          return a valid URI.
     */
    public String getUrl() throws LbReaderException;

    /**
     * Health checker runs in the specified interval time.
     *
     * @return String           value must be > 0
     */
    public String getIntervalInSeconds() throws LbReaderException;

    /**
     *  Timeout where a server is considered un healthy.
     *
     * @return String           value must be > 0
     */
    public String getTimeoutInSeconds() throws LbReaderException;
}
