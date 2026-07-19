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

import javax.management.MBeanAttributeInfo;

/**
 */
public interface AttributeFilter
{
    /**
    @return true to include the Attribute, false otherwise
     */
    public boolean filterAttribute(final MBeanAttributeInfo info);

}






