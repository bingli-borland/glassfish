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


package com.astra.enterprise.appclient.server.core.jws.servedcontent;

import com.astra.enterprise.appclient.server.core.AppClientDeployerHelper;

/**
 *
 * @author tjquinn
 */
public class StandAloneClientTokenHelper extends TokenHelper {

    public StandAloneClientTokenHelper(AppClientDeployerHelper dHelper) {
        super(dHelper);
    }

    @Override
    public String appLibraryExtensions() {
        return "";
    }

    @Override
    protected String anchorSubpath() {
        return "";
    }
}
