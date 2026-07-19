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
 * VerifierTest.java
 *
 * Created on September 20, 2000, 3:39 PM
 */

package com.sun.enterprise.tools.verifier.tests;

import com.sun.enterprise.tools.verifier.Result;
import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.tools.verifier.VerifierTestContext;

/**
 * <p>
 * All tests to be run inside the verifier harness must implement this interface
 * defining the contract between the harness and individual tests
 * <p>
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface VerifierCheck {
    
    /**
     * <p>
     * run an individual test in the Verifier harness
     * </p>
     *
     * @param descriptor deployment descriptor for the archive
     * @return result object containing the result of the individual test
     * performed
     */
    public Result check(Descriptor descriptor);
    public VerifierTestContext getVerifierContext();
    public void setVerifierContext(VerifierTestContext context);
}
