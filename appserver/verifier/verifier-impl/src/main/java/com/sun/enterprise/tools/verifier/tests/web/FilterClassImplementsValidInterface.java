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
 * Filter class must implement a valid interface.
 * Verify that the Filter class implements the javax.servlet.Filter interface
 *
 * @author Jerome Dochez
 * @version 1.0
 */
public class FilterClassImplementsValidInterface extends FilterClass implements WebCheck {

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
                
        if (filterClass==null) {
            return false;
        }
        return testImplementationOf(filterClass, "javax.servlet.Filter", result);
    }
}
