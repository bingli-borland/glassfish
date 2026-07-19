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


package com.astra.enterprise.api.logging;

import java.util.logging.Level;

public class LogLevel extends Level {

    /**
     * Serial version UID constant
     */
    private static final long serialVersionUID = 204716607972038217L;

    /**
     * Level constant for Alert.
     */
    public static final int ALERT_INT = 1050;

    /**
     * Level constant for Emergency
     */
    public static final int EMERGENCY_INT = 1100;

    /**
     * Log level to indicate a system-wide failure condition.
     */
    public static final Level EMERGENCY = new LogLevel("EMERGENCY",
            EMERGENCY_INT);

    /**
     * Log level to indicate a failure condition in one of the subsystems.
     */
    public static final Level ALERT = new LogLevel("ALERT", ALERT_INT);

    /**
     * Constructor to initialize a custom Level instance
     * 
     * @param name
     * @param value
     */
    protected LogLevel(String name, int value) {
        super(name, value);
    }

}
