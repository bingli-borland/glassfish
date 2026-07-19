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



import javax.ejb.Stateless;





//Default is @Local

@Stateless

public class SlessEJB

	implements Sless

{

    public String sayHello() {

	    return "Hello";

    }



    public double computeMidPoint(int min, int max)

	    throws SwapArgumentsException

    {

	    if (min > max) {

		    throw new SwapArgumentsException("("+min+", "+max+")");

	    }

	    return (min*1.0+max)/2.0;

    }

}



