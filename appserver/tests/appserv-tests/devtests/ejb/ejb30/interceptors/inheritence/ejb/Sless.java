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


package com.sun.s1asdev.ejb.ejb30.interceptors.session;



import javax.ejb.Local;



@Local

public interface Sless

{

    public String sayHello();



    public double computeMidPoint(int min, int max)

	    throws SwapArgumentsException;

}



