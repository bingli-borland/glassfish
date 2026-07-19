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


package com.astra.enterprise.weld.ejb;


import org.jboss.weld.ejb.api.SessionObjectReference;

import com.astra.enterprise.ejb.api.EjbContainerServices;

/**
 */
public class  SessionObjectReferenceImpl implements SessionObjectReference
{
    private EjbContainerServices ejbContainerServices;
    private Object ejbRef;

    public SessionObjectReferenceImpl(EjbContainerServices s, Object ref) {
        ejbContainerServices = s;
        ejbRef = ref;
    }

    public <S> S getBusinessObject(java.lang.Class<S> sClass) {


        return ejbContainerServices.getBusinessObject(ejbRef, sClass);
        
    }

    public void remove() {

        ejbContainerServices.remove(ejbRef);

    }

    public boolean isRemoved() {
        return ejbContainerServices.isRemoved(ejbRef);
    }

}
