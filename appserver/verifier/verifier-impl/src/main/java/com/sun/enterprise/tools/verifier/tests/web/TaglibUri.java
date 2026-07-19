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

import javax.servlet.descriptor.*;
import com.sun.enterprise.deployment.*;
import com.sun.enterprise.tools.verifier.*;
import com.sun.enterprise.tools.verifier.tests.*;
import com.astra.enterprise.web.deployment.descriptor.WebBundleDescriptorImpl;


/**
 *  Must check for the existence of the tag library relative to the web.xml.
 *  @author     Arun Jain
 */
public class TaglibUri extends Taglib implements WebCheck {
    

     /** 
     * Tag library existence test.
     * 
     * @param descriptor the Web deployment descriptor
     *   
     * @return <code>Result</code> the results for this assertion
     */
    public Result check(WebBundleDescriptor descriptor) {

	Result result = getInitializedResult();
	ComponentNameConstructor compName = getVerifierContext().getComponentNameConstructor();
        boolean failed = false;
        Iterable<TaglibDescriptor> taglibs = null;
        if (((WebBundleDescriptorImpl)descriptor).getJspConfigDescriptor() != null) {
            taglibs = ((WebBundleDescriptorImpl)descriptor).getJspConfigDescriptor().getTaglibs();
        }

        if (taglibs != null){
            for (TaglibDescriptor taglibDescriptor : taglibs) {
                // test all the Tag lib descriptors.
                String taglibUri = taglibDescriptor.getTaglibURI();
		if (taglibUri.equals("")) {
		    failed = true;
		    result.addErrorDetails(smh.getLocalString
				       ("tests.componentNameConstructor",
					"For [ {0} ]",
					new Object[] {compName.toString()}));
		    result.addErrorDetails(smh.getLocalString
					   (getClass().getName() + ".failed",
					    "Error:  taglib-uri should not be an empty string."));
		    result.setStatus(Result.FAILED);
		    return result;         
		}
            }
	    if (failed == false) {
		result.addGoodDetails(smh.getLocalString
				       ("tests.componentNameConstructor",
					"For [ {0} ]",
					new Object[] {compName.toString()}));
		result.addGoodDetails(smh.getLocalString
                                      (getClass().getName() + ".passed",
                                       "taglib-uri element is a non-empty string."));
		result.setStatus(Result.PASSED);
	    } else {
		result.setStatus(Result.FAILED);
	    }
	    return result;         
            
        } else {
	    result.addNaDetails(smh.getLocalString
				       ("tests.componentNameConstructor",
					"For [ {0} ]",
					new Object[] {compName.toString()}));
            result.notApplicable(smh.getLocalString
                                 (getClass().getName() + ".notApplicable",
                                  "There are no TagLibConfigurationDescriptors within the web archive [ {0} ]",
                                  new Object[] {descriptor.getName()}));
            result.setStatus(Result.NOT_APPLICABLE);       
            return result;
                
        } 
        
        
    }
}
