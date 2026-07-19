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


/*
 * DO NOT USE THIS CODE FOR TOMCAT!!!
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.net.SocketException;

class SlowClient extends Thread {

    Socket s = null;
    static WebTest test;
    public SlowClient(String host,int port,WebTest test) {
        this.test = test;
        setDaemon(true);
        try {
            s = new Socket(host, port);
            start();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void run() {
        try {
            while (true) {
                final OutputStream out = s.getOutputStream();
                out.write(0);
                out.flush();
                try {
                    System.out.println(getName() + " waiting");
                    Thread.sleep(10000);
                } catch (InterruptedException i) {
                    i.printStackTrace();
                }
            }
        } catch(IOException e) {
            test.count.incrementAndGet();
        }
    }
}
