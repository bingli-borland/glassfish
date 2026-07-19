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


package com.sun.enterprise.connectors.naming;

import com.astra.enterprise.api.naming.NamingObjectProxy;

import javax.naming.Context;
import javax.naming.NamingException;


public class ConnectorInternalObjectsProxy implements NamingObjectProxy {

    private Object actualObject = null;

    public ConnectorInternalObjectsProxy(Object o){
        this.actualObject = o;
    }

    public Object create(Context ic) throws NamingException {
        return actualObject;        
    }
}
