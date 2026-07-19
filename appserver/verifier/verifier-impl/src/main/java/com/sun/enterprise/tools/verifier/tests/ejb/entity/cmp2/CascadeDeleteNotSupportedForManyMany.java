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
import com.sun.enterprise.tools.verifier.tests.ComponentNameConstructor;
import com.astra.enterprise.deployment.common.Descriptor;
import com.astra.enterprise.ejb.deployment.descriptor.RelationRoleDescriptor;


/**
 * cascade-delete tag is not supported for many-many relationships
 *
 * @author  Sheetal Vartak
 * @version 
 */
public class CascadeDeleteNotSupportedForManyMany extends CmrFieldTest {

    /**
     * run an individual verifier test of a declated cmr field of the class
     *
     * @param entity the descriptor for the entity bean containing the cmp-field    
     * @param info the descriptor for the declared cmr field
     * @param c the class owning the cmp field
     * @parma r the result object to use to put the test results in
     * 
     * @return true if the test passed
     */            
    protected boolean runIndividualCmrTest(Descriptor descriptor, RelationRoleDescriptor role, Class c, Result result) {
	boolean isMany = false;
	boolean isPartnerMany = false;
	boolean cascadeDelete = false;
	ComponentNameConstructor compName = getVerifierContext().getComponentNameConstructor();

	isMany = role.getIsMany();
	isPartnerMany = (role.getPartner()).getIsMany();
	cascadeDelete = role.getCascadeDelete();
	if(isMany && isPartnerMany && cascadeDelete) {
	    addErrorDetails(result, compName);
	    result.addErrorDetails(smh.getLocalString
		   (getClass().getName() + ".failed",
		    "Error: cascade-delete should not be supported for many-many relationships. Please check Relationship Role [{0}]",
	            new Object[] {role.getName()}));
	    return false;
	} else {
	     result.addGoodDetails(smh.getLocalString
				       ("tests.componentNameConstructor",
					"For [ {0} ]",
					new Object[] {compName.toString()}));
	    result.addGoodDetails(smh.getLocalString
	           (getClass().getName() + ".passed",
		    "cascade-delete is not supported for many-many relationships. Test passed.",
	            new Object[] {}));
	    return true;
	}
    }   
}
