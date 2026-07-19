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


package com.astra.enterprise.webservices;

import com.sun.enterprise.deployment.WebComponentDescriptor;
import java.lang.reflect.Method;

import java.rmi.UnmarshalException;

import javax.xml.namespace.QName;

import javax.xml.rpc.handler.GenericHandler;
import javax.xml.rpc.handler.MessageContext;

/*import com.sun.enterprise.Switch;
import com.sun.enterprise.ComponentInvocation;
import com.sun.enterprise.InvocationManager;*/

import java.util.logging.Logger;
import java.util.logging.Level;

import com.sun.enterprise.web.WebComponentInvocation;
import com.astra.enterprise.api.invocation.InvocationManager;

/**
 * This handler is inserted last in the handler chain for an
 * servlet web service endpoint.  
 *
 * @author Kenneth Saks
 */
public class ServletPostHandler extends GenericHandler {

    private static final Logger logger = LogUtils.getLogger();
    private final WsUtil wsUtil = new WsUtil();

    public ServletPostHandler() {}

    @Override
    public QName[] getHeaders() {
        return new QName[0];
    }

    @Override
    public boolean handleRequest(MessageContext context) {
        WebComponentInvocation inv = null;

        try {
            WebServiceContractImpl wscImpl = WebServiceContractImpl.getInstance();
            InvocationManager invManager = wscImpl.getInvocationManager();
            Object obj = invManager.getCurrentInvocation();
            if (obj instanceof WebComponentInvocation) {
                inv = WebComponentInvocation.class.cast(obj);
                Method webServiceMethodInPreHandler = inv.getWebServiceMethod();
                if (webServiceMethodInPreHandler != null) {
                    // Now that application handlers have run, do another method
                    // lookup and compare the results with the original one.  This
                    // ensures that the application handlers have not changed
                    // the message context in any way that would impact which
                    // method is invoked.
                    Method postHandlerMethod = wsUtil.getInvMethod(
                            (com.sun.xml.rpc.spi.runtime.Tie) inv.getWebServiceTie(), context);
                    if (!webServiceMethodInPreHandler.equals(postHandlerMethod)) {
                        throw new UnmarshalException("Original method " + webServiceMethodInPreHandler
                                + " does not match post-handler method ");
                    }
                }
            }
        } catch(Exception e) {
            logger.log(Level.WARNING, LogUtils.POST_WEBHANDLER_ERROR, e.toString());
            wsUtil.throwSOAPFaultException(e.getMessage(), context);
        }
        return true;
    }
}
