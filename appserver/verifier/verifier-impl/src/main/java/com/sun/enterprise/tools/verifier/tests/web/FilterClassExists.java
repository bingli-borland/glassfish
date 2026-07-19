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


package com.sun.enterprise.tools.verifier.tests.web;

import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.tools.verifier.tests.*;

/** 
 * Filter class exists tests.
 * Verify that the Filter class exists inside the .war file and is loadable.
 * 
 * @author Jerome Dochez
 * @version 1.0
 */
public class FilterClassExists extends FilterClass implements WebCheck {

    /**
     * <p>
     * Run the verifier test against a declared individual filter class
     * </p>
     *
     * @param result is used to put the test results in
     * @param filterClass is the individual filter class object to test
     * @return true if the test pass
     */    

    protected boolean runIndividualFilterTest(Result result, Class filterClass) {

        if (filterClass != null) {
	  
	    result.addGoodDetails(smh.getLocalString
		(getClass().getName() + ".passed",
		 "Filter class [ {0} ] resides in the WEB-INF/classes or WEB-INF/lib directory.",
		  new Object[] {filterClass.getName()}));    
            return true;
        } else
            return false;
    }    

}
