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


package com.astra.enterprise.iiop.api;

import com.astra.enterprise.api.naming.NamespacePrefixes;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;

import org.omg.CORBA.ORB;

import javax.naming.NamingException;

/**
 * Proxy for java:comp/ORB lookups
 *
 *
 * @author Ken Saks
 */
@Service
@NamespacePrefixes(ORBNamingProxy.ORB_CONTEXT)
public class ORBNamingProxy implements NamedNamingObjectProxy {

    static final String ORB_CONTEXT
            = "java:comp/ORB";

    @Inject
    private AnLingXinORBHelper orbHelper;

    public Object handle(String name) throws NamingException {

        ORB orb = null;

        if (ORB_CONTEXT.equals(name)) {
            try {
                orb = orbHelper.getORB();
            } catch(Throwable t) {
                NamingException ne = new NamingException("Error retrieving orb for java:comp/ORB lookup");
                ne.initCause(t);
                throw ne;
            }
        }

        return orb;
    }


}
