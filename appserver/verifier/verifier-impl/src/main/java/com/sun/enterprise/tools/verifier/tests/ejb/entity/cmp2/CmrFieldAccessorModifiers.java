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


package com.sun.enterprise.tools.verifier.tests.ejb.entity.cmp2;

import com.sun.enterprise.tools.verifier.Result;
import com.astra.enterprise.deployment.common.Descriptor;
import com.astra.enterprise.ejb.deployment.descriptor.RelationRoleDescriptor;

/**
 * Container-managed fields declaration test.
 * CMR fields accessor methods should be public and abstract
 *
 * @author  Jerome Dochez
 * @version 
 */
public class CmrFieldAccessorModifiers extends CmrFieldTest {

    /**
     * run an individual verifier test of a declated cmp field of the class
     *
     * @param entity the descriptor for the entity bean containing the cmp-field    
     * @param f the descriptor for the declared cmp field
     * @param c the class owning the cmp field
     * @parma r the result object to use to put the test results in
     * 
     * @return true if the test passed
     */    
    protected boolean runIndividualCmrTest(Descriptor entity, RelationRoleDescriptor rrd, Class c, Result result) {
        return accessorMethodModifiers(rrd.getCMRField(), c, result);
    }
}
