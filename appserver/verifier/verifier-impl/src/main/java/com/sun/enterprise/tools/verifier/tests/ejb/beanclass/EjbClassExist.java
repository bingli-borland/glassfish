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


package com.sun.enterprise.tools.verifier.tests.ejb.beanclass;

import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.tools.verifier.Verifier;
import com.sun.enterprise.tools.verifier.tests.ComponentNameConstructor;
import com.sun.enterprise.tools.verifier.tests.ejb.EjbCheck;
import com.sun.enterprise.tools.verifier.tests.ejb.EjbTest;
import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

import java.util.logging.Level;

/**
 * Bean class test.
 * Verify that the bean class exist and is loadable.
 */

public class EjbClassExist extends EjbTest implements EjbCheck {

    /**
     * Bean class test.
     * Verify that the bean class exist and is loadable.
     *
     * @param descriptor the Enterprise Java Bean deployment descriptor
     *
     * @return <code>Result</code> the results for this assertion
     */
    public Result check(EjbDescriptor descriptor) {

	Result result = getInitializedResult();
	ComponentNameConstructor compName = getVerifierContext().getComponentNameConstructor();

	// verify that the bean class exist and is loadable
	try {
        Class.forName(descriptor.getEjbClassName(), false, getVerifierContext().getClassLoader());
	    result.addGoodDetails(smh.getLocalString
				  ("tests.componentNameConstructor",
				   "For [ {0} ]",
				   new Object[] {compName.toString()}));
	    result.passed(smh.getLocalString
			  (getClass().getName() + ".passed",
			   "Bean class [ {0} ] exist and is loadable.",
			   new Object[] {descriptor.getEjbClassName()}));

	} catch (NoClassDefFoundError e) {
//	    e.printStackTrace();
	    logger.log(Level.FINE, "Can't find class " + e.getMessage());
	    result.addErrorDetails(smh.getLocalString
				   ("tests.componentNameConstructor",
				    "For [ {0} ]",
				    new Object[] {compName.toString()}));
	    result.failed(smh.getLocalString
			  (getClass().getName() + ".failed",
			   "Error: Bean class [ {0} ] does not exist or is not loadable.",
			   new Object[] {descriptor.getEjbClassName()}));
	} catch (ClassNotFoundException e) {
	    Verifier.debug(e);
	    result.addErrorDetails(smh.getLocalString
				   ("tests.componentNameConstructor",
				    "For [ {0} ]",
				    new Object[] {compName.toString()}));
	    result.failed(smh.getLocalString
			  (getClass().getName() + ".failed",
			   "Error: Bean class [ {0} ] does not exist or is not loadable.",
			   new Object[] {descriptor.getEjbClassName()}));
	} catch (Exception e) {
//	    e.printStackTrace();
	    result.addErrorDetails(smh.getLocalString
				   ("tests.componentNameConstructor",
				    "For [ {0} ]",
				    new Object[] {compName.toString()}));
	    result.failed(smh.getLocalString
			  (getClass().getName() + ".failed",
			   "Error: Bean class [ {0} ] does not exist or is not loadable.",
			   new Object[] {descriptor.getEjbClassName()}));
	}
	return result;
    }
}
