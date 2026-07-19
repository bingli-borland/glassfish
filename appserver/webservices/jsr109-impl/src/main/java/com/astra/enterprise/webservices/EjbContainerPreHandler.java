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

import javax.xml.namespace.QName;

import javax.xml.rpc.handler.GenericHandler;
import javax.xml.rpc.handler.MessageContext;

import java.util.logging.Logger;
import java.lang.reflect.Method;
import java.text.MessageFormat;

import com.astra.enterprise.api.invocation.InvocationManager;
import com.astra.enterprise.ejb.api.EJBInvocation;

/**
 * This handler is inserted first in the handler chain for an
 * ejb web service endpoint.  It performs security authorization 
 * before any of the application handlers are invoked, as required
 * by JSR 109.
 *
 * @author Kenneth Saks
 */
public class EjbContainerPreHandler extends GenericHandler {

    private static final Logger logger = LogUtils.getLogger();
    private final WsUtil wsUtil = new WsUtil();

    public EjbContainerPreHandler() {}

    @Override
    public QName[] getHeaders() {
        return new QName[0];
    }

    @Override
    public boolean handleRequest(MessageContext context) {
        EJBInvocation inv = null;
        try {
            WebServiceContractImpl wscImpl = WebServiceContractImpl.getInstance();
            InvocationManager invManager = wscImpl.getInvocationManager();
            Object obj = invManager.getCurrentInvocation();
            if (obj instanceof EJBInvocation) {
                inv = EJBInvocation.class.cast(obj);
                Method method = wsUtil.getInvMethod(
                        (com.sun.xml.rpc.spi.runtime.Tie) inv.getWebServiceTie(), context);
                inv.setWebServiceMethod(method);
                if (!inv.authorizeWebService(method)) {
                    throw new Exception(format(logger.getResourceBundle().getString(LogUtils.CLIENT_UNAUTHORIZED),
                            method.toString()));
                }
            }
        } catch(Exception e) {
            wsUtil.throwSOAPFaultException(e.getMessage(), context);
        }
        return true;
    }

    private String format(String key, String ... values){
        return MessageFormat.format(key, (Object [])values);
    }
}
