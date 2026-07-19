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


package admin;

import java.io.*;
import java.net.*;

/**
 *
 * @author bnevins
 */
class FakeServer implements Runnable{

    public static void main(String[] args) {
        int port = -1;
        try {
            port = Integer.parseInt(args[0]);
        }
        catch (Exception e) {
            System.out.println("USAGE:  FakeServer port-number");
            System.exit(1);
        }
        FakeServer fakeServer = new FakeServer(port);
        fakeServer.run();
    }


    FakeServer(int port) {
        this.port = port;
    }

    public void run() {
        try {
            while (true) {
                ServerSocket listener = new ServerSocket(port);
                Socket server = listener.accept();
            }
        }
        catch (IOException ioe) {
            System.out.println("IOException: " + ioe);
            ioe.printStackTrace();
        }

    }
    private final int port;
}
