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

import java.lang.reflect.Method;
import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.tools.verifier.Result;

/**
 * Container-managed fields declaration test.
 * CMP fields accessor methods names must the field name with the first
 * letter uppercased and prefixed with get and set
 *
 * @author  Jerome Dochez
 * @version 
 */
public class CmpFieldAccessor extends CmpFieldTest {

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
    protected boolean runIndividualCmpFieldTest(Descriptor entity, Descriptor persistentField, Class c, Result result) {
        
        return isAccessorDeclared(persistentField.getName(), null, c, result);
    }
}
