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


package com.sun.enterprise.tools.verifier.tests.ejb.messagebean;

import com.sun.enterprise.tools.verifier.Result;
import com.astra.enterprise.ejb.deployment.descriptor.EjbMessageBeanDescriptor;


/**
 * Verify that message beans implement the MessageDrivenBean interface
 *
 * @author  Jerome Dochez
 * @version 
 */
public class ImplementsMessageDrivenBean extends MessageBeanTest {

    /** 
     * Run a verifier test against an individual declared message
     * drive bean component
     * 
     * @param descriptor the Enterprise Java Bean deployment descriptor
     *   
     * @return <code>Result</code> the results for this assertion
     */
    public Result check(EjbMessageBeanDescriptor descriptor) {
        
        Result result = getInitializedResult();
        Class mbc = loadMessageBeanClass(descriptor, result);
        testImplementationOf(mbc, "javax.ejb.MessageDrivenBean", result);
        return result;
    }
}
