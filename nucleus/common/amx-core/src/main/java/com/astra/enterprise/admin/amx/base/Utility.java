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

/**
Marker interface which indicates that this MBean is a utility object.
Utilities objects are usually singletons, but are not required to be so.
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
public interface Utility
{
}
