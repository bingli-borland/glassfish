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


package com.sun.web.security;


import com.sun.logging.LogDomains;
import java.util.logging.Logger;
import org.apache.catalina.Realm;
import org.apache.catalina.core.ContainerBase;
import com.astra.enterprise.api.invocation.ComponentInvocation;
import com.astra.enterprise.api.invocation.ComponentInvocation.ComponentInvocationType;
import com.astra.enterprise.api.invocation.ComponentInvocationHandler;
import com.astra.enterprise.api.invocation.RegisteredComponentInvocationHandler;
import com.astra.enterprise.api.invocation.InvocationException;
import com.astra.enterprise.api.invocation.InvocationManager;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;

import javax.inject.Inject;

@Service(name="webSecurityCIH")
@Singleton
public class WebSecurityComponentInvocationHandler implements RegisteredComponentInvocationHandler {

    private static Logger _logger = null;
    
    @Inject
    private InvocationManager invManager;
    
    static {
        _logger = LogDomains.getLogger(WebSecurityComponentInvocationHandler.class, LogDomains.EJB_LOGGER);
    }

    private ComponentInvocationHandler webSecurityCompInvHandler = new ComponentInvocationHandler() {

        public void beforePreInvoke(ComponentInvocationType invType,
                ComponentInvocation prevInv, ComponentInvocation newInv) throws InvocationException {
            if (invType == ComponentInvocationType.SERVLET_INVOCATION) {
                Object cont = newInv.getContainer();
                if (cont instanceof ContainerBase) {
                    Realm realm = ((ContainerBase) cont).getRealm();
                    if (realm instanceof RealmAdapter) {
                        ((RealmAdapter) realm).preSetRunAsIdentity(newInv);
                    }
                }
            }
        }

        public void afterPreInvoke(ComponentInvocationType invType,
                ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {
        }

        public void beforePostInvoke(ComponentInvocationType invType,
                ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {
        }

        public void afterPostInvoke(ComponentInvocationType invType,
                ComponentInvocation prevInv, ComponentInvocation curInv) throws InvocationException {
            if (invType == ComponentInvocationType.SERVLET_INVOCATION) {
                Object cont = curInv.getContainer();
                if (cont instanceof ContainerBase) {
                    Realm realm = ((ContainerBase) cont).getRealm();
                    if (realm instanceof RealmAdapter) {
                        ((RealmAdapter) realm).postSetRunAsIdentity(curInv);
                    }
                }
            }
        }
    };

    
    public ComponentInvocationHandler getComponentInvocationHandler() {
        return webSecurityCompInvHandler;
    }
    
    public void register() {
        invManager.registerComponentInvocationHandler(ComponentInvocationType.SERVLET_INVOCATION, this);
    }
    
    

}
