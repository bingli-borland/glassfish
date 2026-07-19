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


package com.astra.enterprise.persistence.ejb.entitybean.container.cache;

import com.sun.appserv.util.cache.Cache;

/**
 * An interface for accessing EJB(Local)Object caches
 *
 * @author Mahesh Kannan
 */

public interface EJBObjectCache
    extends Cache 
{
    public Object get(Object key, boolean incrementRefCount);
    
    public Object put(Object key, Object value, boolean incrementRefCount);
    
    public Object remove(Object key, boolean decrementRefCount);
    
    public void init(int maxEntries, int numberOfVictimsToSelect,
       long timeout, float loadFactor, java.util.Properties props);
    
    public void setEJBObjectCacheListener(EJBObjectCacheListener listener);
}
