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


package com.astra.enterprise.admin.amx.impl.mbean;

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.base.Ext;

/**
Extensions.
 */
public class ExtImpl extends AMXImplBase // implements Ext
{

    public ExtImpl(final ObjectName parentObjectName) {
        super(parentObjectName, Ext.class);
    }
    //  children are added elsewhere, by other modules
}











