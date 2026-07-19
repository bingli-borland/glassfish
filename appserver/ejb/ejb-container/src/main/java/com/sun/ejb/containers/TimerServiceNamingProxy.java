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

import com.astra.enterprise.api.naming.NamespacePrefixes;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.invocation.ComponentInvocation;

import com.sun.ejb.EjbInvocation;

import org.jvnet.hk2.annotations.Service;

import javax.naming.NamingException;

/**
 * Proxy for creating TimerService instances when requested by lookup or injection.
 * NamingManager will call the handle() method when the JNDI name is looked up.
 * Will return the instance that corresponds to the known name.
 *
 * @author Marina Vatkina
 */
@Service
@NamespacePrefixes(TimerServiceNamingProxy.EJB_TIMER_SERVICE)
public class TimerServiceNamingProxy 
        implements NamedNamingObjectProxy {

    static final String EJB_TIMER_SERVICE
            = "java:comp/TimerService";

    public Object handle(String name) throws NamingException {

        if (EJB_TIMER_SERVICE.equals(name)) {
            return getTimerServiceWrapper();
        }
        return null;
    }

    private Object getTimerServiceWrapper() {

        // Cannot store EjbContainerUtilImpl.getInstance() in an instance 
        // variable because it shouldn't be accessed before EJB container 
        // is initialized. 
        // NamedNamingObjectProxy is initialized on the first lookup.

        ComponentInvocation currentInv = 
                EjbContainerUtilImpl.getInstance().getCurrentInvocation();

        if(currentInv == null) {
            throw new IllegalStateException("no current invocation");
        } else if (currentInv.getInvocationType() !=
                   ComponentInvocation.ComponentInvocationType.EJB_INVOCATION) {
            throw new IllegalStateException
                    ("Illegal invocation type for EJB Context : "
                     + currentInv.getInvocationType());
        }

        EJBTimerService ejbTimerService = EJBTimerService.getEJBTimerService();
        if( ejbTimerService == null ) {
            throw new IllegalStateException("EJB Timer Service not " +
                                            "available");
        }

        return new EJBTimerServiceWrapper
                (ejbTimerService, (EJBContextImpl) ((EjbInvocation) currentInv).context);
    }
}
