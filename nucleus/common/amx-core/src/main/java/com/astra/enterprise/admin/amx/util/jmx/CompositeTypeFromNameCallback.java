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


package com.astra.enterprise.admin.amx.util.jmx;

import javax.management.openmbean.OpenType;

/**
In some cases, such as null values, a CompositeType cannot be 
determined.  This callback is invoked to get a CompositeType
given a name.
 */
public interface CompositeTypeFromNameCallback
{
    public OpenType getOpenTypeFromName(String name);

}
