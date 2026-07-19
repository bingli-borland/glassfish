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


package com.astra.enterprise.admin.rest.client;

import javax.ws.rs.client.Client;

/**
 *
 * @author jasonlee
 */
public abstract class RestLeaf extends RestClientBase {

    public RestLeaf(Client c, RestClientBase p) {
        super(c, p);
    }

}
