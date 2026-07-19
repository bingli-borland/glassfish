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
import javax.management.ObjectName;

import java.util.Set;
import com.astra.enterprise.admin.amx.annotation.ManagedOperation;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;
import org.glassfish.external.amx.AMXGlassfish;

import com.astra.enterprise.admin.amx.util.jmx.JMXUtil;

/**
    MBean providing server-side support for AMX eg for efficiency or other
    reasons.
 */
@AMXMBeanMetadata(type="mbean-tracker",singleton=true, globalSingleton=true, leaf=true)
public interface MBeanTrackerMBean
{
    public static final ObjectName MBEAN_TRACKER_OBJECT_NAME = JMXUtil.newObjectName(AMXGlassfish.DEFAULT.amxSupportDomain(), "type=mbean-tracker");

    /**
        Get all children of the specified MBean.  An empty set is returned
        if no children are found.
    */
    @ManagedOperation
    public Set<ObjectName> getChildrenOf(final ObjectName parent);
    
    @ManagedOperation
    public ObjectName getParentOf(final ObjectName child);
    
    @ManagedAttribute
    public boolean getEmitMBeanStatus();
    
    @ManagedAttribute
    public void setEmitMBeanStatus(boolean emit);
}











