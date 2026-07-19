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


package com.sun.enterprise.connectors.jms.inflow;

/**
 * Represents the properties of MDBContainer.
 *
 * @author Binod P.G
 */
public final class MdbContainerProps {

    private static int cmtMaxRuntimeExceptions;
    private static int reconnectDelayInSeconds;
    private static int reconnectMaxRetries;
    private static boolean reconnectEnabled;

    /**
     * Sets the max runtime exception that are allowed.
     *
     * @param v value.
     */
    public synchronized  static void setMaxRuntimeExceptions(int v){
        cmtMaxRuntimeExceptions = v;
    }

    /**
     * Retrives the max runtime exception that are allowed.
     *
     * @return int value
     */
    public synchronized static int getMaxRuntimeExceptions() {
        return cmtMaxRuntimeExceptions;
    }

    /**
     * Sets the reconnect delay in seconds.
     *
     * @param v value.
     */
    public synchronized static void setReconnectDelay(int v) {
        reconnectDelayInSeconds = v;
    }

    /**
     * Retrieves the reconnect delay in seconds.
     *
     * @return int value
     */
    public synchronized static int getReconnectDelay() {
        return reconnectDelayInSeconds;
    }

    /**
     * Sets the reconnect max retries.
     *
     * @param v value.
     */
    public synchronized static void setReconnectMaxRetries(int v) {
        reconnectMaxRetries = v;
    }

    /**
     * Gets the reconnect max retries.
     *
     * @return int value
     */
    public synchronized static int getReconnectMaxRetries() {
        return reconnectMaxRetries;
    }

    /**
     * Sets reconnect enabled flag.
     *
     * @param v value.
     */
    public synchronized static void setReconnectEnabled(boolean v){
        reconnectEnabled = v;
    }

    /**
     * Gets reconnect enabled flag.
     *
     * @return boolean indicating whether reconnect is enabled or not.
     */
    public synchronized static boolean getReconnectEnabled() {
        return reconnectEnabled;
    }

}
