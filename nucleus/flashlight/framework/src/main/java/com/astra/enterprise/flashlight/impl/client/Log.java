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


package com.astra.enterprise.flashlight.impl.client;

import com.sun.enterprise.util.Utility;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.flashlight.FlashlightLoggerInfo;

/**
 * Nice easy simple fast (and therefore more likely to use!) class for logging
 * messages. Has built-in support for local strings. If the string is not found
 * then the infrastructure logger code will look for 'log strings'
 *
 * @author Byron Nevins
 */
final class Log {

    private static final Logger logger;

    static {
        logger = FlashlightLoggerInfo.getLogger();

        if (Boolean.parseBoolean(Utility.getEnvOrProp("AS_DEBUG")))
            logger.setLevel(Level.ALL);
    }

    static Logger getLogger() {
        return logger;
    }

    static void finer(String msg, Object... objs) {
        logger.finer(Strings.get(msg, objs));
    }

    static void fine(String msg, Object... objs) {
        logger.fine(Strings.get(msg, objs));
    }

    static void info(String msg, Object... objs) {
        logger.info(Strings.get(msg, objs));
    }

    static void warning(String msg, Object... objs) {
        logger.warning(Strings.get(msg, objs));
    }

    static void severe(String msg, Object... objs) {
        logger.severe(Strings.get(msg, objs));
    }
}
