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


package com.astra.enterprise.resources.javamail;

import java.util.logging.Level;
import org.glassfish.logging.annotation.LoggerInfo;

/**
 * Capture JavaMail debug output.
 */
public class MailLogOutputStream extends LogOutputStream {
    @LoggerInfo(subsystem = "MAIL", description = "Java Mail Logger", publish=true)
    private static final String JAVAMAIL_DOMAIN = "javax.mail";

    public MailLogOutputStream() {
        super(JAVAMAIL_DOMAIN, Level.FINE);
    }

    /**
     * All output except detained protocol traces starts with "DEBUG".
     * Log protocol traces at lower level.
     * <p/>
     * NOTE: protocol trace output can include lines that start with
     * "DEBUG" so this isn't perfect.
     */
    protected void log(String msg) {
        if (msg.startsWith("DEBUG"))
            logger.log(Level.FINE, msg);
        else
            logger.log(Level.FINER, msg);
    }
}
