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


package test.ejb.slsbnicmt;
import org.testng.annotations.*;
import org.testng.Assert;

import java.io.*;
import java.net.*;

public class SlsbnicmtTestNG {

    private static final String TEST_NAME =
        "ejb-slsbnicmt";
   
    private String strContextRoot="/slsbnicmt";

//    static String result = "";
    String host=System.getProperty("http.host");
    String port=System.getProperty("http.port");
           

    @Test(groups = { "init" })
    public void EJBInject() throws Exception{
        boolean result=false;       
        try{
            result = test("EJBInject");
            Assert.assertEquals(result, true,"Unexpected Results");
        }catch(Exception e){
            e.printStackTrace();
        throw new Exception(e);
        }
    }

    @Test(dependsOnGroups = { "init.*" })
    public void JpaPersist() throws Exception{
        boolean result = false;
        try{
            result = test("JpaPersist");
            Assert.assertEquals(result, true,"Unexpected Results");
        }catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(dependsOnMethods = { "JpaPersist" })
    public void JpaRemove() throws Exception{
        boolean result=false;
        try{
            result = test("JpaRemove");
            Assert.assertEquals(result, true,"Unexpected Results");
        }catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    @Test(dependsOnMethods = { "JpaRemove" })
    public void JpaVerify() throws Exception{
        boolean result=false;
        try{
            result = test("JpaVerify");
            Assert.assertEquals(result, true,"Unexpected Results");
        }catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }
    }

    private boolean test(String c) throws Exception {
        String EXPECTED_RESPONSE = "Test:Pass";
        String TEST_CASE = TEST_NAME + ":" + c;
        boolean result=false;
        String url = "http://" + host + ":" + port + strContextRoot + 
                     "/test?tc=" + c;
        //System.out.println("url="+url);

        HttpURLConnection conn = (HttpURLConnection)
            (new URL(url)).openConnection();
        int code = conn.getResponseCode();
        if (code != 200) {
            System.err.println("Unexpected return code: " + code);
        } else {
            InputStream is = conn.getInputStream();
            BufferedReader input = new BufferedReader(new InputStreamReader(is));
            String line = null;
	    while ((line = input.readLine()) != null) {
            if (line.contains(EXPECTED_RESPONSE)) {
                result = true;
                break;
            }	    
        }  }
        return result;
    }

    public static void echo(String msg) {
        System.out.println(msg);
    }
}
