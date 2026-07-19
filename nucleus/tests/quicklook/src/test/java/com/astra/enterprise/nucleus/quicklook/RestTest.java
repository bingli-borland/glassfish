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


package com.astra.enterprise.nucleus.quicklook;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

@Test
public class RestTest {

    public void testManagementEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain.xml");
            assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    public void testMonitoringEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/monitoring/domain.xml");
            assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    public void testAdminCommandEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain/version.xml");
            assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    public void testChildConfigBeanEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain/applications.xml");
            assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    public void testPostGetDelete() {
        deleteNode(); // This should almost always fail, so we don't check the status. Just need to clean up from any prior runs
        assertEquals(200, createNode());
        assertEquals(200, getNode());
        assertEquals(200, deleteNode());
    }

    protected HttpURLConnection getConnection(String url) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestProperty("X-AnLingXin-3", "true");
        connection.setRequestProperty("X-Requested-By", "dummy");
        return connection;
    }

    private int createNode() {
        HttpURLConnection connection = null;
        try {
            String parameters = "name=myConfigNode";
            connection = getConnection("http://localhost:4848/management/domain/nodes/create-node-config");
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setRequestProperty("Content-Length", "" + Integer.toString(parameters.getBytes().length));
            connection.setUseCaches(false);
            connection.setDoInput(true);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Language", "en-US");
            DataOutputStream wr = new DataOutputStream(connection.getOutputStream());
            wr.writeBytes(parameters);
            wr.flush();
            wr.close();
            return connection.getResponseCode();
        } catch (Exception ex) {
            fail(ex.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }

        return -1;
    }

    private int getNode() {
        HttpURLConnection connection = null;
        try {
            connection = getConnection("http://localhost:4848/management/domain/nodes/node/myConfigNode");
            return connection.getResponseCode();
        } catch (Exception ex) {
            fail(ex.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }

        return -1;
    }

    private int deleteNode() {
        HttpURLConnection connection = null;
        try {
            connection = getConnection("http://localhost:4848/management/domain/nodes/delete-node-config?name=myConfigNode");
            connection.setRequestMethod("DELETE");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setDoOutput(true);
            return connection.getResponseCode();
        } catch (Exception ex) {
            fail(ex.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }

        return -1;
    }
}
