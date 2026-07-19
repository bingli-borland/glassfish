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

import javax.inject.Inject;
import java.io.IOException;

/**
 * Tests for IllegalStateException when sendMessage is called after
 * close method.
 *
 * @author Jitendra Kotamraju
 */
@ServerSentEvent("/exception")
public class ExceptionHandler extends ServerSentEventHandler {

    @Override
    public void onConnected(ServerSentEventConnection con) {
        super.onConnected(con);
        try {
            con.sendMessage("message1");
            con.close();
            try {
                con.sendMessage("message2");
            } catch(IllegalStateException expected) {
                System.out.println("Received expected IllegalStateException");
            }
        } catch(IOException ioe) {
            ioe.printStackTrace();
        }
    }

}
