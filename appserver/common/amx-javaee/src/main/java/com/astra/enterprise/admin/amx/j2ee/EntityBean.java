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


package com.astra.enterprise.admin.amx.j2ee;
 

import javax.management.j2ee.statistics.EntityBeanStats;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

/**
 */
@AMXMBeanMetadata(type=J2EETypes.ENTITY_BEAN, leaf=true)
public interface EntityBean extends EJB
{	
}
