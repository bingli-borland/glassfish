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


package com.sun.grizzly.samples.websockets;

import org.glassfish.grizzly.websockets.WebSocketEngine;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import java.util.logging.Logger;

public class WebSocketsServlet extends HttpServlet {
    static final Logger logger = Logger.getLogger(WebSocketEngine.WEBSOCKET);
    private final ChatApplication app = new ChatApplication();
    @Override
    public void init(ServletConfig config) throws ServletException {
        WebSocketEngine.getEngine().register(new ChatApplication());
    }
}
