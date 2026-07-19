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


package com.sun.enterprise.util;

import java.util.StringTokenizer;

/**
 * Represents a host and a port in a convenient package that also
 * accepts a convenient constructor.
 */
public class HostAndPort {
    private final String host;
    private final int port;
    private final boolean secure;

    /**
     * Construct a HostAndPort object.
     *
     * @param   host    the host name
     * @param   port    the port number
     * @param   secure  does this host require a secure (SSL) connection?
     */
    public HostAndPort(String host, int port, boolean secure) {
        this.host = host;
        this.port = port;
        this.secure = secure;
    }

    public HostAndPort(HostAndPort rhs) {
        this(rhs.host, rhs.port, rhs.secure);
    }

    public HostAndPort(String host, int port) {
        this(host, port, false);
    }

    /**
     * Construct a new HostAndPort from a string of the form "host:port".
     *
     * @param  str string of the form "host:port"
     */
    public HostAndPort(String str) {
        StringTokenizer tokenizer = new StringTokenizer(str, ":", false);

        host = tokenizer.nextToken();

        final String portString = tokenizer.nextToken();
        port = Integer.parseInt(portString);
        secure = false;
    }

    public boolean isSecure() {
        return secure;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        if (port == 0) {
            return secure ? 8181 : 8080;    // default ports
        } else {
            return port;
        }
    }

    public String toString() {
        return host + ":" + port;
    }
}
