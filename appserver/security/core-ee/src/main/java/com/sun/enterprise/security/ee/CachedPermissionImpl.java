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

public class CachedPermissionImpl extends Object implements CachedPermission {

    PermissionCache permissionCache;
    Permission permission;
    Epoch epoch;

    public CachedPermissionImpl(PermissionCache c, Permission p) {
	this.permissionCache = c;
	this.permission = p;
	epoch = new Epoch();
    }

    public Permission getPermission() {
	return this.permission;
    }

    public PermissionCache getPermissionCache() {
	return this.permissionCache;
    }

    //synchronization done in PermissionCache
    public boolean checkPermission() {
	boolean granted = false;
	if (permissionCache != null) {
	    granted = permissionCache.checkPermission(this.permission,this.epoch);
	}
	return granted;
    }

    // used to hold last result obtained from cache and cache epoch.
    // epoch is used by PermissionCache to determine when result is out of date.
    static class Epoch {

	int epoch;
	boolean granted;

	Epoch() {
	    this.epoch = 0;
	    this.granted = false;
	}
    }

}



