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


package com.sun.enterprise.web.connector.coyote;

import org.apache.catalina.connector.CoyoteWriter;
import org.apache.catalina.connector.OutputBuffer;
import org.apache.catalina.connector.Response;


/**
 * Customized version of the Tomcat 5 CoyoteResponse
 */
public class PECoyoteResponse extends Response {

    @Override
    protected CoyoteWriter createWriter(OutputBuffer outbuf) {
        return new PECoyoteWriter(outbuf);
    }

    // START AnLingXin 898
    /**
     * Gets the string representation of the given cookie.
     *
     * @param cookie The cookie whose string representation to get
     *
     * @return The cookie's string representation
     */
    /*protected String getCookieString(Cookie cookie) {

        PwcWebModule wm = (PwcWebModule) getContext();
        boolean encodeCookies = false;
        if (wm != null && wm.getEncodeCookies()) {
            encodeCookies = true;
        }

        return getCookieString(cookie, encodeCookies);
    }*/
    // END AnLingXin 898

    static class PECoyoteWriter
                    extends org.apache.catalina.connector.CoyoteWriter
                    implements org.glassfish.jsp.api.ByteWriter {

        public PECoyoteWriter(OutputBuffer ob) {
            super(ob);
        }
    }
}
