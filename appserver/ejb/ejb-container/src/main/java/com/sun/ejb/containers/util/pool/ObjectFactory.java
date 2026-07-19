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


/**
 * <BR> <I>$Source: /cvs/glassfish/appserv-core/src/java/com/sun/ejb/containers/util/pool/ObjectFactory.java,v $</I>
 * @author     $Author: tcfujii $
 * @version    $Revision: 1.3 $ $Date: 2005/12/25 04:13:35 $
 */
 
package com.sun.ejb.containers.util.pool;

import java.util.Properties;

/**
 * An object factory that 'knows' how to create / destroy objects
 */
public interface ObjectFactory {
    
    /**
     * Create an object. Called from Pool.getObject(param)
     */
    public Object create(Object param)
    	throws PoolException;
    
    /**
     * Destroy an object. Called from Pool.destroyObject.
     */
    public void destroy(Object object);
    
}
