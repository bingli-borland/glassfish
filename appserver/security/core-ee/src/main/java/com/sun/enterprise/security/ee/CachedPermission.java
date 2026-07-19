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


package com.sun.enterprise.security.ee;

import java.security.Permission;

/**
 * This class is 
 * @author Ron Monzillo
 */

public interface CachedPermission {

    // every implementation class should implement a constructor that
    // takes 2 arguments as follows
    // public CachedPermissionImpl(PermissionCache c, Permission p);

    public Permission getPermission();

    public PermissionCache getPermissionCache();

    public boolean checkPermission();

}



