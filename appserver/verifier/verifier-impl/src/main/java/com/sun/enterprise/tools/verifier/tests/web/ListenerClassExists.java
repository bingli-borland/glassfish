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

/** 
 * Listener class exists tests.
 * Verify that the Listener class exists inside the .war file and is loadable.
 *
 * @author Jerome Dochez
 * @version 1.0
 */
public class ListenerClassExists extends ListenerClass implements WebCheck {

    /**
     * <p>
     * Run the verifier test against a declared individual listener class
     * </p>
     *
     * @param result is used to put the test results in
     * @param listenerClass is the individual listener class object to test
     * @return true if the test pass
     */
    protected boolean runIndividualListenerTest(Result result, Class listenerClass) {
        if (listenerClass != null) {

	    result.addGoodDetails(smh.getLocalString
		(getClass().getName() + ".passed",
		 "Listener class [ {0} ] resides in the WEB-INF/classes directory.",
		  new Object[] {listenerClass.getName()}));    
            return true;
        } else
            return false;
    }
}
