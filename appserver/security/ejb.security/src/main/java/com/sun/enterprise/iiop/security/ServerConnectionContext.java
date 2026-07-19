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


package com.sun.enterprise.iiop.security;

import java.io.*;
import java.net.Socket;


public final class ServerConnectionContext implements Serializable {
    private transient Socket socket = null;

    /**
     * Default constructor.
     */
    public ServerConnectionContext() {
    }

    /**
     * Create the security mechanism context. This is stored in TLS.
     */
    public ServerConnectionContext(Socket sock) {
	this.socket = sock;
    }

    /**
     * Return the socket for this connection.
     */
    public Socket getSocket() {
	return socket;
    }

    /**
     * Set the socket for this connection.
     */
    public void setSocket(Socket s) {
	socket = s;
    }

    public String toString() {
	String s = "Socket=" + socket;
	return s;
    }
}


