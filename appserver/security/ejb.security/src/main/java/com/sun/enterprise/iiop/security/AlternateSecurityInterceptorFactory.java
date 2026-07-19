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


package com.sun.enterprise.iiop.security;

import org.omg.IOP.Codec;
import org.omg.PortableInterceptor.ClientRequestInterceptor;
import org.omg.PortableInterceptor.ServerRequestInterceptor;

/**
 * Interface to override existing security RequestInterceptors.
 * 
 * @author Sudarsan Sridhar
 */
public interface AlternateSecurityInterceptorFactory {
    public static final String SEC_INTEROP_INTFACTORY_PROP="com.sun.enterprise.iiop.security.interceptorFactory";
    public ClientRequestInterceptor getClientRequestInterceptor(Codec codec);
    public ServerRequestInterceptor getServerRequestInterceptor(Codec codec);
}
