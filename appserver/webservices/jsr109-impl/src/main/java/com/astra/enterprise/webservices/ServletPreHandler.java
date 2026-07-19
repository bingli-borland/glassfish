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
import java.util.logging.Level;
import com.astra.enterprise.api.invocation.InvocationManager;

import com.sun.enterprise.web.WebComponentInvocation;

import com.sun.xml.rpc.server.http.Implementor;
import com.sun.xml.rpc.server.http.MessageContextProperties;

/**
 * This handler is inserted first in the handler chain for an
 * servlet web service endpoint.  
 *
 * @author Kenneth Saks
 */
public class ServletPreHandler extends GenericHandler {

    private static Logger logger = LogUtils.getLogger();
    private final WsUtil wsUtil = new WsUtil();

    public ServletPreHandler() {}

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
                com.sun.xml.rpc.spi.runtime.Tie tie
                        = (com.sun.xml.rpc.spi.runtime.Tie) inv.getWebServiceTie();
                if (tie == null) {
                    Implementor implementor = (Implementor) context.getProperty(MessageContextProperties.IMPLEMENTOR);
                    tie = implementor.getTie();
                    inv.setWebServiceTie(tie);
                }
                inv.setWebServiceMethod(wsUtil.getInvMethod(tie, context));
            }

        } catch(Exception e) {
            logger.log(Level.WARNING, LogUtils.PRE_WEBHANDLER_ERROR, e.toString());
            wsUtil.throwSOAPFaultException(e.getMessage(), context);
        }
        return true;
    }
}
