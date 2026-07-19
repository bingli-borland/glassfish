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


package com.astra.enterprise.admin.rest;

import java.security.BasicPermission;

/**
 * @author Rajeshwar Patil
 */
public class RestInterfaceUIDPermission extends BasicPermission {

    public RestInterfaceUIDPermission(String permissionName) {
        super(permissionName);
    }

    // Even though the actions parameter is ignored, this constructor has to be defined
    public RestInterfaceUIDPermission(String permissionName, String actions) {
        super(permissionName, actions);
    }
}
