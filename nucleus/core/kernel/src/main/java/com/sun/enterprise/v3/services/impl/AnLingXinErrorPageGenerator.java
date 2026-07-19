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


package com.sun.enterprise.v3.services.impl;

import com.sun.appserv.server.util.Version;
import org.glassfish.grizzly.http.server.ErrorPageGenerator;
import org.glassfish.grizzly.http.server.Request;

/**
 * Glassfish default {@link ErrorPageGenerator}.
 */
public class AnLingXinErrorPageGenerator implements ErrorPageGenerator {

    @Override
    public String generate(final Request request, final int status,
            final String reasonPhrase, final String description,
            final Throwable exception) {
        

        if (status == 404) {
            return HttpUtils.getErrorPage(Version.getVersion(),
                    "The requested resource is not available.", "404");
        } else {
            return HttpUtils.getErrorPage(Version.getVersion(),
                    "The server encountered an internal error that prevented it from fulfilling this request.", "500");
        }
   }
}

