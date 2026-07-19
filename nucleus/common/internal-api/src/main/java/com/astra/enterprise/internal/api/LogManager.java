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


package com.astra.enterprise.internal.api;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Handler;
import org.jvnet.hk2.annotations.Contract;

/**
 */@Contract
public interface LogManager {
    Map<String, String> getLoggingProperties() throws IOException;

    File getLoggingFile() throws IOException;

    /**
     * Adds a new handler to the root logger
     *
     * @param handler handler to be iadded.
     */
    void addHandler(Handler handler);
}
