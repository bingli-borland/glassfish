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


package com.astra.enterprise.appclient.server.core;

/**
 * Constants used in different parts of the deployment implementation
 *
 * @author  Jerome ochez
 */
public interface DeploymentImplConstants {
    
    public static final String ClientJarSuffix = "Client.jar";
    /*
     * Use this property to select the desired client jar genration senario.
     * Possible values are:
     * "transition" : current default. use the new simple applient jar maker
     *                when appropriate.  otherwise, defer to the original one.
     * "combo"      : near future default. use the new simple appclient jar 
     *                maker when appropriate.  otherwise, defer to new ear 
     *                appclient maker
     * "ear"        : use only the new ear appclient make
     * "original"   : use the original implementation (to verify regression)
     */
    public static final String 
        CLIENT_JAR_MAKER_CHOICE = "client.jar.maker.choice";

    /*
     * Internal implementation constant.  NOT a supported system property.
     */
    public static final String 
        USE_MODULE_CLIENT_JAR_MAKER = "use.module.client.jar.maker";
}
