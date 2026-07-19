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


package com.sun.enterprise.security.appclient.integration;

import java.util.List;
import javax.security.auth.Subject;
import javax.security.auth.callback.CallbackHandler;
import com.astra.enterprise.appclient.client.acc.config.MessageSecurityConfig;
import com.astra.enterprise.appclient.client.acc.config.TargetServer;
import org.jvnet.hk2.annotations.Contract;

/**
 * The Interface usable by AppClient Container for configuring the
 * Security Runtime.
 * 
 * @author Kumar Jayanti
 */
@Contract
public interface AppClientSecurityInfo {
    
    public enum CredentialType { 
        USERNAME_PASSWORD, CERTIFICATE, ALL
    };

    
    /**
     * Initialize Security Runtime for the AppContainerr (Stores, SecurityManager, JSR 196 etc)
     * 
     * @param container the Appclient Configuration Object
     * @param handler the CallbackHandler
     * @param appclientCredType The CredentialType of the Appclient
     * @param username the static username if any was configured
     * @param password the static password if any was configured
     * @Param isJWS set to true if it is Java WebStart client
     * @Param useGUIAuth flag when set to true indicates the use of GUI Authentication
     */
    public void initializeSecurity(
            List<TargetServer> tServers,
            List<MessageSecurityConfig> msgSecConfigs,
            CallbackHandler handler,
            CredentialType appclientCredType,
            String username, char[] password,
            boolean isJWS, boolean useGUIAuth);

    
    /**
     * @param type the credential type
     * @return the integer encoding for this type
     */
    public int getCredentialEncoding(CredentialType type);
   
    /**
     * Do a client login using the CredentialType
     * @param credType
     * @return
     */
    public Subject  doClientLogin(CredentialType credType);

    /**
     * Clears the Client's current Security Context.
     */
    public void clearClientSecurityContext();

    /**
     * Check if the Login attempt was cancelled.
     * @return boolean indicating whether the login attempt was cancelled.
     */
    public boolean isLoginCancelled();
}
