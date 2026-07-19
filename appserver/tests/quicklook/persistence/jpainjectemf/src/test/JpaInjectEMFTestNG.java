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


package test.jpa.jpainjectemf;
import org.testng.annotations.Configuration;
import org.testng.annotations.ExpectedExceptions;
import org.testng.annotations.Test;
import org.testng.annotations.*;
import org.testng.Assert;

import java.io.*;
import java.net.*;
import java.util.*;


public class JpaInjectEMFTestNG {

    private String strContextRoot="/jpainjectemf";

    static String result = "";
    String host=System.getProperty("http.host");
    String port=System.getProperty("http.port");
           

    @Test(groups = { "init" })
    public void persistWithInjectEMF() throws Exception{
        boolean result=false;       

        try{

          result = test("llinit");
	  Assert.assertEquals(result, true,"Unexpected Results");

        }catch(Exception e){

	  e.printStackTrace();
	  throw new Exception(e);

        }
    }

    @Test(dependsOnGroups = { "init.*" })
    public void lazyLoadingByQuery() throws Exception{
        boolean result=false;        

        try{

            result = test("llquery");               
  	    Assert.assertEquals(result, true,"Unexpected Results");

        }catch(Exception e){
            e.printStackTrace();
            throw new Exception(e);
        }

    }

    private boolean test(String c) throws Exception {
        String EXPECTED_RESPONSE = c + ":pass";
        boolean result=false;
        String url = "http://" + host + ":" + port + strContextRoot + 
                     "/jpa?testcase=" + c;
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
	    }
	    
        }    
	return result;
    }

    public static void echo(String msg) {
        System.out.println(msg);
    }

}
