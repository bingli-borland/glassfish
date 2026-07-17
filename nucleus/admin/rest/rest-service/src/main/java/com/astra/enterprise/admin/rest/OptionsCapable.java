/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.rest;

import javax.ws.rs.core.UriInfo;

/**
 *
 * @author jdlee
 */
public interface OptionsCapable {
    UriInfo getUriInfo();
    void setUriInfo(UriInfo uriInfo);
}
