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


package com.sun.common.util.logging;

public class LoggingPropertyNames {

    public static final String AstraFileHandler = "com.sun.enterprise.server.logging.AstraFileHandler.";

    public static final String SyslogHandler = "com.sun.enterprise.server.logging.SyslogHandler.";

    public static final String logRotationLimitInBytes = AstraFileHandler + "rotationLimitInBytes";

    public static final String logRotationTimelimitInMinutes = AstraFileHandler + "rotationTimelimitInMinutes";

    public static final String file = AstraFileHandler + "file";

    public static final String logFormatter = AstraFileHandler + "formatter";

    public static final String logHandler = "handlers";

    public static final String useSystemLogging = SyslogHandler + "useSystemLogging";

    public static final String retainErrorStatisticsForHours = AstraFileHandler + "retainErrorsStasticsForHours";

    public static final String logFilter = AstraFileHandler + "logFilterClass";

    public static final String logToConsole = AstraFileHandler + "logtoConsole";

    public static final String alarms = AstraFileHandler + "alarms";


    public static final String MAX_QUEUE_SIZE = AstraFileHandler + "maxQueueSize";

    public static final String QUEUE_FLUSH_FREQUENCY = AstraFileHandler + "queueFlushFrequency";

}

