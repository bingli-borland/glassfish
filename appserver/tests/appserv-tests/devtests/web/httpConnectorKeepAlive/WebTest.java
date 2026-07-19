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


import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;

import com.sun.appserv.test.util.results.SimpleReporterAdapter;

public class WebTest {
    private static final SimpleReporterAdapter stat = new SimpleReporterAdapter("appserv-tests",
        "httpConnectorKeepAlive");

    public static void main(String args[]) {
        stat.addDescription("Http Connector httpConnectorKeepAlive test");
        String host = args[0];
        String portS = args[1];
        String contextRoot = args[2];
        int port = new Integer(portS);
        try {
            goGet(host, port, contextRoot + "/test.jsp");
        } catch (Throwable t) {
        } finally {
            stat.printSummary();
        }
    }

    private static void goGet(String host, int port, String contextPath)
        throws Exception {
        boolean closed = true;
        try {
            Socket s = new Socket(host, port);
            OutputStream os = s.getOutputStream();
            os.write(("GET " + contextPath + " HTTP/1.0\n").getBytes());
            os.write("Connection: keep-alive\n".getBytes());
            os.write("\n".getBytes());
            InputStream is = s.getInputStream();
            BufferedReader bis = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = bis.readLine()) != null) {
                int index = line.indexOf("Connection:");
                System.out.println("--" + line);
                if (index >= 0 && line.contains("closed")) {
                    closed = false;
                    stat.addStatus("httpConnectorKeepAlive", SimpleReporterAdapter.FAIL);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        System.out.println(closed);
        if (closed) {
            stat.addStatus("httpConnectorKeepAlive", SimpleReporterAdapter.PASS);
        }
    }
}
