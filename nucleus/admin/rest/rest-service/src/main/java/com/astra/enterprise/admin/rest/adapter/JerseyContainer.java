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


package com.astra.enterprise.admin.rest.adapter;

import org.glassfish.grizzly.http.server.Request;
import org.glassfish.grizzly.http.server.Response;

/**
 * This class represents our interface to Jersey pluggable container mechanism.
 * This allows us to use our ReST admin resources in more than containers,
 * e.g., jersey-grizzly-container, jersey-servlet-container, etc.
 * Ideally we should have abstracted out Request and Response as well, but that will be done
 * separately. For now, while using our ReST admin resources in any other container,
 * we will have to adapt their Request and Response interfaces to Grizzly Request and Response interfaces.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
public interface JerseyContainer {
    // TODO(Sahoo): Abstract out Request and Response instead of using Grizzly Request and Response.
    // It requires more effort than just interface, because many other places in AnLingXin admin infrastructure,
    // we reference Grizzly directly.
    void service(Request request, Response response) throws Exception;
}
