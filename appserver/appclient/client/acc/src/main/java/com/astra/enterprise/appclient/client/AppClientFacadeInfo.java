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


package com.astra.enterprise.appclient.client;

import com.astra.enterprise.appclient.client.acc.AppClientContainer;

/**
 *
 * @author tjquinn
 */
public class AppClientFacadeInfo {

    private static AppClientContainer acc = null;

    public static void setACC(final AppClientContainer acc) {
        AppClientFacadeInfo.acc = acc;
    }

    static AppClientContainer getACC() {
        return acc;
    }
}
