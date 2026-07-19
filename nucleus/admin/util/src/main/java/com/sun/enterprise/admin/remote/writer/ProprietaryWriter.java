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


package com.sun.enterprise.admin.remote.writer;

import java.io.IOException;
import java.net.HttpURLConnection;

/**
 *
 * @author martinmares
 */
public interface ProprietaryWriter {

    boolean isWriteable(final Object entity);

    void writeTo(final Object entity, final HttpURLConnection urlConnection) throws IOException;
    
}
