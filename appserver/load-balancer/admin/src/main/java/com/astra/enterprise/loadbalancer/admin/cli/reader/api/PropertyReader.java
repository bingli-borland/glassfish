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
 * Provides property information relavant to Load balancer tier.
 *
 * @author Satish Viswanatham
 */
public interface PropertyReader extends BaseReader {

    /**
     * Returns name of the property
     *
     * @return String           name of the property
     */
    public String getName() throws LbReaderException;

    /**
     * Returns value of the property
     *
     * @return String           name of the value
     */
    public String getValue() throws LbReaderException;

    /**
     * Returns description of the property
     *
     * @return String           description of the property
     */
    public String getDescription() throws LbReaderException;
}
