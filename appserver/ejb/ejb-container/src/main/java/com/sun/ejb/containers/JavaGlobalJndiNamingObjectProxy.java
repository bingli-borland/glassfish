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


package com.sun.ejb.containers;

import com.astra.enterprise.api.naming.NamingObjectProxy;

import javax.naming.Context;

/**
 * Used to register portable global JNDI names for LOCAL EJB 2.x / 3.x references.
 * @author Mahesh Kannan
 */
public class JavaGlobalJndiNamingObjectProxy
    implements NamingObjectProxy {
    private BaseContainer container;

    private String intfName;

    public JavaGlobalJndiNamingObjectProxy(BaseContainer container, String intfName) {
        this.container = container;
        this.intfName = intfName;
    }

    public Object create(Context ic) {
        GenericEJBLocalHome genericLocalHome =
                container.getEJBLocalBusinessHome(intfName);
        return genericLocalHome.create(intfName);
    }
}
