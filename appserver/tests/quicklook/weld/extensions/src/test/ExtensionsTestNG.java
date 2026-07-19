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


package test.web.extensions;

import org.testng.annotations.*;
import org.testng.Assert;
import java.io.*;
import java.net.*;

/**
 * Test Weld extension beans
 *
 * @author Santiago.PericasGeertsen@sun.com
 */
public class ExtensionsTestNG {

    private String strContextRoot="extensions";

    String m_host="";
    String m_port="";

    @BeforeMethod
    public void beforeTest(){
        m_host=System.getProperty("http.host");
        m_port=System.getProperty("http.port");
    }

    @Test(groups = {"pulse"})
    public void extensionBeanReferenceTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/ExtensionBean";
            boolean result = checkForString(testurl, "ExtensionBean");
            Assert.assertEquals(result, true, "Unexpected HTML");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(groups = {"pulse"})
    public void extensionBeanObserversTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/ExtensionBean";
            boolean result = checkForString(testurl, "false");
            Assert.assertEquals(result, false, "Unexpected HTML");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(groups = {"pulse"})
    public void webBeanTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/WebBean";
            boolean result = checkForString(testurl, "BEAN15");
            Assert.assertEquals(result, true, "Unexpected HTML");
        } catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(groups = {"pulse"})
    public void jarExtensionBeanReferenceTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/JarExtensionBean";
            boolean result = checkForString(testurl, "ExtensionBean");
            Assert.assertEquals(result, true, "Unexpected HTML");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(groups = {"pulse"})
    public void jarExtensionBeanObserversTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/JarExtensionBean";
            boolean result = checkForString(testurl, "false");
            Assert.assertEquals(result, false, "Unexpected HTML");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(groups = {"pulse"})
    public void injectionTargetAdaptionTest() throws Exception {
        try {
            String testurl;
            testurl = "http://" + m_host  + ":" + m_port + "/"
                    + strContextRoot +"/WebBean";
            boolean result = checkForString(testurl, "false");
            Assert.assertEquals(result, false, "Unexpected HTML");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    private boolean checkForString(String testurl, String str) throws Exception {
        URL url = new URL(testurl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();

        InputStream is = conn.getInputStream();
        BufferedReader input = new BufferedReader(new InputStreamReader(is));

        String line = null;
        boolean result = false;
        String testLine = null;
        while ((line = input.readLine()) != null) {
            if (line.indexOf(str) != -1) {
                result = true;
                testLine = line;
            }
        }
        return result;
    }
}
