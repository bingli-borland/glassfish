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


package com.astra.enterprise.sse.videoplayer;

import com.astra.enterprise.sse.api.*;

import javax.servlet.annotation.*;
import javax.servlet.http.*;
import javax.inject.Inject;
import java.io.IOException;

/**
 * @author Jitendra Kotamraju
 */
@WebServlet("/remotecontrol/*")
public class PlayerServlet extends HttpServlet {
    @Inject
    PlayingStatus broadcastStatus;

    @Inject @ServerSentEventContext("/notifications")
    ServerSentEventHandlerContext<NotificationsHandler> ctxt;

    public void doGet(HttpServletRequest req, HttpServletResponse res) {
        System.out.println("Got Servlet Request Path="+req.getPathInfo());
        String path = req.getPathInfo();
        if (path != null) {
            if (path.equals("/play")) {
                broadcastStatus.setStatus("play");
                sendEvent("play");
                res.setStatus(200);
                return;
            } else if (path.equals("/pause")) {
                broadcastStatus.setStatus("pause");
                sendEvent("pause");
                res.setStatus(200);
                return;
            }
        }
        res.setStatus(500);
    }

    private void sendEvent(String event) {
        String command = "{\"type\":\""+event+"\"}";
        for(NotificationsHandler handler : ctxt.getHandlers()) {
            handler.sendMessage(command);
        }
    }

}
