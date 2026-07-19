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


package com.astra.enterprise.iiop.impl;


import com.sun.enterprise.deployment.EjbDescriptor;

//TODO: This class is in an Impl dir, we probably need to create a 
//Contract in the orb-connector module that can be used inside security/ejb.security
public class CSIv2Policy extends org.omg.CORBA.LocalObject
                    implements org.omg.CORBA.Policy {
    
    private EjbDescriptor ejbDescriptor;
    
    public CSIv2Policy(EjbDescriptor ejbDescriptor) {
	this.ejbDescriptor = ejbDescriptor;
    }

    public int policy_type() {
	return POARemoteReferenceFactory.CSIv2_POLICY_TYPE;
    }

    public org.omg.CORBA.Policy copy() {
	return new CSIv2Policy(ejbDescriptor);
    }

    public void destroy() {
    }

    public EjbDescriptor getEjbDescriptor() {
	return ejbDescriptor;
    }
}
