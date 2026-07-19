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


package com.astra.enterprise.devtests.web.allowencodedslash;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import com.sun.appserv.test.BaseDevTest;

public class AllowEncodedSlash extends BaseDevTest {
    public static void main(String[] args) throws IOException {
        new AllowEncodedSlash().run();
    }

    @Override
    protected String getTestName() {
        return "allow-encoded-slash";
    }

    @Override
    protected String getTestDescription() {
        return "allow-encoded-slash";
    }

    public void run() throws IOException {
        String adminPort = antProp("admin.port");
        try {
            setAllowed(false);
            fetch(adminPort, 500, 1);
        } finally {
            setAllowed(true);
            fetch(adminPort, 200, 1);
            stat.printSummary();
        }
    }

    private void setAllowed(final boolean allowed) {
        report("set-encoding-" + allowed, asadmin("set",
            "configs.config.server-config.network-config.protocols.protocol.admin-listener.http.encoded-slash-enabled=" + allowed));
        report("stop-domain-" + allowed, asadmin("stop-domain"));
        report("start-domain-" + allowed, asadmin("start-domain"));
    }

    private void fetch(final String adminPort, final int expectedCode, final int count) throws IOException {
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL("http://localhost:" + adminPort + "/management/domain/resources/jdbc-resource/jdbc%2F__TimerPool.xml").openConnection();
            connection.setRequestProperty("X-AnLingXin-3", "true");
            System.out.println("Connection response code returned "+connection.getResponseCode()); 
            report("response-" + expectedCode + "-try-" + count, expectedCode == connection.getResponseCode());
        } finally {
            if(connection != null) {
                connection.disconnect();
            }
        }
    }
}
