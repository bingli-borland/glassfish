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


/*
 * InvocationTrace.java
 *
 * Created on November 22, 2004, 4:35 PM
 */

package com.astra.enterprise.webservices.monitoring;

import com.astra.enterprise.webservices.SOAPMessageContext;

import java.util.logging.Level;
import java.io.ByteArrayOutputStream;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.astra.enterprise.webservices.LogUtils;

/**
 * An invocation trace contains the timestamp os a particular
 * message invocation, the stringified SOAP request and 
 * response or the SOAP Faults if the invocation resulted in one.
 * <p><b>NOT THREAD SAFE: mutable instance variables</b>
 *
 * @author Jerome Dochez
 */
public class MessageTraceImpl implements MessageTrace {
        
    private Endpoint source;
    private String soapMessage=null;
    private TransportInfo transportInfo=null;
    
    /** Creates a new instance of InvocationTrace */
    public MessageTraceImpl() {
        
    }
    
    /** 
     * Return the SOAPMessage as a string including the SOAPHeaders or not
     * @param includeHeaders the soap headers.
     * @return the soap message
     */ 
    public String getMessage(boolean includeHeaders) {

        if (soapMessage!=null) {
            if (includeHeaders) {
                return soapMessage;
            }
        
            Pattern p = Pattern.compile("<env:Body>.*</env:Body>");
            Matcher m = p.matcher(soapMessage);
            if (m.find()) {
                return soapMessage.substring(m.start(),m.end());
            } else {
                return soapMessage;
            }
        }
        return null;
    }
    
    /**
     * Return the endpoint where this message originated from
     */
    public Endpoint getEndpoint() {
        return source;
    }
    
    public void setMessageContext(com.sun.xml.rpc.spi.runtime.SOAPMessageContext soapMessageCtx) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            soapMessageCtx.getMessage().writeTo(baos);
        } catch(Exception e) {
            WebServiceEngineImpl.sLogger.log(Level.WARNING, LogUtils.CANNOT_LOG_SOAPMSG, e.getMessage());
        }

        soapMessage = baos.toString();
    }    
    
    public void setMessageContext(SOAPMessageContext soapMessageCtx) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();        
        try {
            soapMessageCtx.getMessage().writeTo(baos);       
        } catch(Exception e) {
            WebServiceEngineImpl.sLogger.log(Level.WARNING, LogUtils.CANNOT_LOG_SOAPMSG, e.getMessage());
        }    

        soapMessage = baos.toString();          
    }
    
    
    public void setEndpoint(Endpoint source) {
        this.source = source;
    }
    
    public TransportInfo getTransportInfo() {
        return transportInfo;
    }
    
    public void setTransportInfo(TransportInfo info) {
        transportInfo = info;
    }
}
