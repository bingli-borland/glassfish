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


package com.sun.enterprise.security.ee.authorize;

import java.lang.reflect.Method;

import com.sun.enterprise.security.authorize.PolicyContextDelegate;
import com.astra.enterprise.api.invocation.ComponentInvocation;
import com.astra.enterprise.ejb.api.EJBInvocation;
import org.jvnet.hk2.annotations.Service;

/**
 * This class is primarily a delegate for PolicyContextHandler related queries
 * But also handles Authorization of WebServiceInvocations
 * @author Kumar
 */
@Service(name="EJB")
public class EJBPolicyContextDelegate implements PolicyContextDelegate {

    public Object getEnterpriseBean(ComponentInvocation inv) {
        if (inv instanceof EJBInvocation) {
            return ((EJBInvocation)inv).getJaccEjb();
        }
        return null;
    }
    
    public Object getEJbArguments(ComponentInvocation inv) {
        if (inv instanceof EJBInvocation) {
            EJBInvocation eInv = (EJBInvocation) inv;
            if (eInv.isAWebService()) {
                return null;
            } else {
                return (eInv.getMethodParams() != null) ? eInv.getMethodParams() : new Object[0];
            }
        }
        return null;
    }
    
    public Object getSOAPMessage(ComponentInvocation inv) {
        if (inv instanceof EJBInvocation) {
            EJBInvocation eInv = (EJBInvocation) inv;
            if (eInv.isAWebService()) {
               //TODO:V3 does this violate JACC spec?, we may have to convert to SOAPMessage on demand
               //return eInv.getSOAPMessage();
                return eInv.getMessage();
            }
        }
        return null;
    }

    public void setSOAPMessage(Object message, ComponentInvocation inv) {
         if (inv instanceof EJBInvocation) {
            EJBInvocation eInv = (EJBInvocation) inv;
            if (eInv.isAWebService()) {
               eInv.setMessage(message);
            }
        }
    }

    public boolean authorize(ComponentInvocation inv, Method m) throws Exception {
         Exception ie = null;
         if (inv instanceof EJBInvocation) {
             return ((EJBInvocation)inv).authorizeWebService(m);
             
         }
         return true;
    }
    
}
