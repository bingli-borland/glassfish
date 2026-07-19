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


package com.astra.enterprise.grizzly.config.ssl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Default server socket factory. Doesn't do much except give us plain ol' server sockets.
 *
 * @author db@eng.sun.com
 * @author Harish Prabandham
 */
class DefaultServerSocketFactory extends ServerSocketFactory {
    DefaultServerSocketFactory() {
    }

    public ServerSocket createSocket(int port) throws IOException {
        return new ServerSocket(port);
    }

    public ServerSocket createSocket(int port, int backlog) throws IOException {
        return new ServerSocket(port, backlog);
    }

    public ServerSocket createSocket(int port, int backlog, InetAddress ifAddress) throws IOException {
        return new ServerSocket(port, backlog, ifAddress);
    }

    public Socket acceptSocket(ServerSocket socket) throws IOException {
        return socket.accept();
    }

    public void handshake(Socket sock) throws IOException {
    }

    public void init() throws IOException {
    }
}
