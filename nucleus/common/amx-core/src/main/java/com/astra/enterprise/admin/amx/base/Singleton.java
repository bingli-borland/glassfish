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


package com.astra.enterprise.admin.amx.base;

import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;
import com.astra.enterprise.admin.amx.core.AMXProxy;

/**
A marker interface which indicates that this MBean is one-of-a-kind *within its scope*.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
public interface Singleton extends AMXProxy
{
}


