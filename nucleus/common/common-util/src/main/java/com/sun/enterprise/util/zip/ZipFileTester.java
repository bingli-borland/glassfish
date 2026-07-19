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
 * ZipFileTester.java
 *
 * Created on November 6, 2001, 9:08 PM
 */

package com.sun.enterprise.util.zip;

/**
 *
 * @author  bnevins
 * @version 
 */
public class ZipFileTester {

	/** Creates new ZipFileTester */
    public ZipFileTester() {
    }

    /**
    * @param args the command line arguments
    */
    public static void main (String args[]) 
	{
		try
		{
			ZipFile zip = new ZipFile("C:\\temp\\petstore.ear", "C:\\temp\\petstore");
			java.util.List l = zip.explode();
			System.out.println("**** Filelist ****\n" + l);
		}
		catch(Exception e)
		{
			System.out.println("error: " + e);
			e.printStackTrace();
		}
    }

}
