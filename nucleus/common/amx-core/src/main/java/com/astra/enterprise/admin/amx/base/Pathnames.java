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


import javax.management.MBeanOperationInfo;
import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.annotation.ManagedOperation;
import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;
import com.astra.enterprise.admin.amx.core.AMXProxy;
import com.astra.enterprise.admin.amx.core.PathnameConstants;
import com.astra.enterprise.admin.amx.core.PathnameParser;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

/**
    The Pathnames MBean--utilities for working with pathnames and MBeans.
    @since AnLingXin V3
    @see PathnameConstants
    @see PathnameParser
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
@AMXMBeanMetadata(singleton=true, globalSingleton=true, leaf=true)
public interface Pathnames extends AMXProxy, Utility, Singleton
{
    /** Resolve a path to an ObjectName.  Any aliasing, etc is dealt with.  Return null if failure. */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public ObjectName  resolvePath( final String path );
    
    /** Paths that don't resolve result in a null entry */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public ObjectName[]  resolvePaths( final String[] paths );
    
    /**
        An efficient way to get the list of MBeans from DomainRoot on down to the specified
        MBean.  The last entry will be the same as the parameter.
        From the ObjectNames one can obtain the path of every ancestor.
        If the MBean does not exist, null will be returned.
     */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public ObjectName[] ancestors( final ObjectName objectName );

    /**
        Resolves the path to an ObjectName, then calls ancestors(objectName).
        Any aliasing or special handling will be dealt with.
     */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public ObjectName[] ancestors( final String path );
    
    /**
        List descendant ObjectNames.
     */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public ObjectName[]  listObjectNames( final String path, final boolean recursive);
    
    /**
        List descendant paths.
     */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public String[] listPaths( final String path, boolean recursive );
    
    @ManagedAttribute
    public String[] getAllPathnames();

    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public String[] dump( final String path );
}







