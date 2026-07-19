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


package com.sun.enterprise.tools.verifier.tests.ejb;

import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.tools.verifier.tests.ComponentNameConstructor;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

/**
 * Enterprise bean's name test.
 * The Bean provider must assign a logical name to each enterprise bean in 
 * the ejb-jar file.
 */
public class EjbLogicalName extends EjbTest implements EjbCheck {

    /**
     * Enterprise bean's name test.
     * The Bean provider must assign a logical name to each enterprise bean in 
     * the ejb-jar file.
     *
     * @param descriptor the Enterprise Java Bean deployment descriptor 
     *
     * @return <code>Result</code> the results for this assertion
     */
    public Result check(EjbDescriptor descriptor) {

        Result result = getInitializedResult();
        String ejbName = descriptor.getName();
        ComponentNameConstructor compName = getVerifierContext().getComponentNameConstructor();
        if (!ejbName.equals("")) {
            // as long as it's not blank, test should pass
            //result.passed("EJB logical name is : "+ejbName);
            addGoodDetails(result, compName);
            result.passed(smh.getLocalString
                    (getClass().getName() + ".passed",
                            "EJB logical name is: [ {0} ]",
                            new Object[] {ejbName}));
        } else {
            addErrorDetails(result, compName);
            // it's blank, test should not pass
            result.failed(smh.getLocalString
                    (getClass().getName() + ".failed",
                            "Error: EJB logical name cannot be blank."));
        }
        return result;
    }
}

