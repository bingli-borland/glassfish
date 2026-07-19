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


package test.web.numberguess;

import org.testng.annotations.Configuration;
import org.testng.annotations.ExpectedExceptions;
import org.testng.annotations.Test;
import org.testng.annotations.*;
import org.testng.Assert;


import java.io.*;
import java.net.*;
import java.util.*;

/**
 * Simple TestNG client for basic WAR 
 *
 */
public class NumberGuessTestNG {

    private String strContextRoot="numberguess";

    static String result = "";
    String m_host="";
    String m_port="";

    @BeforeMethod
    public void beforeTest(){
        m_host=System.getProperty("http.host");
        m_port=System.getProperty("http.port");
    }

    @Test(groups ={ "pulse"} ) // test method
    public void appDeployedFirstPagetest() throws Exception {

        try{
            String testurl = "http://" + m_host  + ":" + m_port +
                    "/"+ strContextRoot+"/home.jsf";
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
                if(line.indexOf("thinking of a number between")!=-1){
                    result = true;            
                    testLine = line;
                }
            }     
            Assert.assertEquals(result, true,"Unexpected HTML");
        }catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }
    }
}
