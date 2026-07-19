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


package com.sun.enterprise.admin.remote.reader;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/**
 *
 * @author martinmares
 */
public interface ProprietaryReader<T> {

    public boolean isReadable(final Class<?> type, final String contentType);

//    public T readFrom(final HttpURLConnection urlConnection) throws IOException;
    
    public T readFrom(final InputStream is, final String contentType) throws IOException;
    
}
