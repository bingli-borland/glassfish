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

import java.util.Map;

import javax.management.MBeanOperationInfo;
import com.astra.enterprise.admin.amx.core.AMXProxy;
import com.astra.enterprise.admin.amx.annotation.*;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;
import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;



/**
    @since AnLingXin V3
 */
@Taxonomy(stability = Stability.UNCOMMITTED)
@AMXMBeanMetadata(singleton=true, globalSingleton=true, leaf=true)
public interface Realms extends AMXProxy, Utility, Singleton
{
    /** get the names of all realms */
    @ManagedAttribute
    public String[] getRealmNames();
    @ManagedAttribute
    public String[] getPredefinedAuthRealmClassNames();
    
    @ManagedAttribute
    public String getDefaultRealmName();
    @ManagedAttribute
    public void   setDefaultRealmName(String realmName);

    @ManagedOperation(impact=MBeanOperationInfo.ACTION)
    public void addUser( String realm, String user, String password, String[] groupList );
    @ManagedOperation(impact=MBeanOperationInfo.ACTION)
    public void updateUser( String realm, String user, String newUser, String password, String[] groupList );
    @ManagedOperation(impact=MBeanOperationInfo.ACTION)
    public void removeUser(String realm, String user);

    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public String[] getUserNames(String realm);
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public String[] getGroupNames(String realm);

    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public Map<String,Object> getUserAttributes(final String realm, final String user);

    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public String[] getGroupNames(String realm, String user);

    /** @return true if the realm implementation support User Management (add,remove,update user) */
    @ManagedOperation(impact=MBeanOperationInfo.INFO)
    public boolean supportsUserManagement(final String realmName);
    
    /** @return the username of any user that uses an empty password */
    @ManagedAttribute
    public String getAnonymousUser();
}










