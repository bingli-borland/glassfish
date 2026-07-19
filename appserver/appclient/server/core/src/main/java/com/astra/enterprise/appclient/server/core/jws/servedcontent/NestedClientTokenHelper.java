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

import com.astra.enterprise.appclient.server.core.NestedAppClientDeployerHelper;
import com.astra.enterprise.appclient.server.core.jws.NamingConventions;

/**
 *
 * @author tjquinn
 */
public class NestedClientTokenHelper extends TokenHelper {

    private final NestedAppClientDeployerHelper dh;
    public NestedClientTokenHelper(NestedAppClientDeployerHelper dHelper) {
        super(dHelper);
        dh = dHelper;
    }


    @Override
    public String appLibraryExtensions() {
        return dh.appLibraryExtensions();
    }

    @Override
    protected String anchorSubpath() {
        return NamingConventions.anchorSubpathForNestedClient(
                dHelper().clientName());
    }
}
