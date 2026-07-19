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

    public static final String ALXFileHandler = "com.sun.enterprise.server.logging.ALXFileHandler.";

    public static final String SyslogHandler = "com.sun.enterprise.server.logging.SyslogHandler.";

    public static final String logRotationLimitInBytes = ALXFileHandler + "rotationLimitInBytes";

    public static final String logRotationTimelimitInMinutes = ALXFileHandler + "rotationTimelimitInMinutes";

    public static final String file = ALXFileHandler + "file";

    public static final String logFormatter = ALXFileHandler + "formatter";

    public static final String logHandler = "handlers";

    public static final String useSystemLogging = SyslogHandler + "useSystemLogging";

    public static final String retainErrorStatisticsForHours = ALXFileHandler + "retainErrorsStasticsForHours";

    public static final String logFilter = ALXFileHandler + "logFilterClass";

    public static final String logToConsole = ALXFileHandler + "logtoConsole";

    public static final String alarms = ALXFileHandler + "alarms";


    public static final String MAX_QUEUE_SIZE = ALXFileHandler + "maxQueueSize";

    public static final String QUEUE_FLUSH_FREQUENCY = ALXFileHandler + "queueFlushFrequency";

}

