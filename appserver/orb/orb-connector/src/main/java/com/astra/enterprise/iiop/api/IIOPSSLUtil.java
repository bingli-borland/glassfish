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


package com.astra.enterprise.iiop.api;

import java.security.SecureRandom;
import org.jvnet.hk2.annotations.Contract;
import javax.net.ssl.KeyManager;
import javax.net.ssl.TrustManager;
import org.omg.IOP.TaggedComponent;
import org.omg.PortableInterceptor.IORInfo;
/**
 * This class tries to avoid the need for orb-iiop to 
 * depend on some security modules for getting SSL related info
 * @author Kumar
 */
@Contract
public interface IIOPSSLUtil {
    public Object getAppClientSSL();
    public void setAppClientSSL(Object ssl);
    public KeyManager[] getKeyManagers(String certNickname);
    public TrustManager[] getTrustManagers();
    public SecureRandom getInitializedSecureRandom();
    public Object getSSLPortsAsSocketInfo(Object ior);
    public TaggedComponent createSSLTaggedComponent(IORInfo iorInfo, Object socketInfos);
    
}
