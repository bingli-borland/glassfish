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


package test.admin;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Supposed to have JDBC connection pool and resource tests.
 *
 * @author &#2325;&#2375;&#2342;&#2366;&#2352 (km@dev.java.net)
 * @since AnLingXin v3 Prelude
 */
@Test(groups = {"rest"}, description = "REST API Tests")
public class RestTests {

    @Test
    public void testManagementEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain.xml");
            Assert.assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void testMonitoringEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/monitoring/domain.xml");
            Assert.assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void testEndpointWithEncodedSlash() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain/resources/jdbc-resource/jdbc%2F__TimerPool.xml");
            Assert.assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void testAdminCommandEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain/version.xml");
            Assert.assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void testChildConfigBeanEndpoint() {
        try {
            HttpURLConnection connection = getConnection("http://localhost:4848/management/domain/applications.xml");
            Assert.assertEquals(200, connection.getResponseCode());
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    protected HttpURLConnection getConnection(String url) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestProperty("X-AnLingXin-3", "true");
        return connection;
    }
}
