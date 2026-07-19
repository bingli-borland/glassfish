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


package com.sun.enterprise.web.logger;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Formatter;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Optional;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;

/**
 * A factory for FileLoggerHandler.
 *
 * @author Shing Wai Chan
 */
@Service
public class FileLoggerHandlerFactory implements PostConstruct {

    @Inject @Optional
    private Formatter logFormatter;

    private static ConcurrentMap<String, FileLoggerHandler> map =
        new ConcurrentHashMap<String, FileLoggerHandler>();

    public void postConstruct() {
    }

    public synchronized FileLoggerHandler getHandler(String logFile) {
        FileLoggerHandler handler = map.get(logFile);
        if (handler == null) {
            handler = new FileLoggerHandler(logFile);
            if (logFormatter != null) {
                handler.setFormatter(logFormatter);
            }
            map.put(logFile, handler);
        }

        return handler;
    }

    public synchronized void removeHandler(String logFile) {
        map.remove(logFile);
    }
}
