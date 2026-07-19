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
 * ConnectionFactoryImpl.java
 *
 * Created on September 29, 2000, 10:57 AM
 */

package com.sun.enterprise.tools.verifier.tests.connector.cci;

import com.sun.enterprise.tools.verifier.tests.connector.ConnectorTest;
import com.sun.enterprise.tools.verifier.tests.connector.ConnectorCheck;
import com.sun.enterprise.tools.verifier.Result;
import com.sun.enterprise.deployment.ConnectorDescriptor;
import com.sun.enterprise.tools.verifier.tests.*;
import com.sun.enterprise.tools.verifier.tests.*;


/**
 * test for the existence of the class defined in the deployment descriptors
 * connectionfactory-impl-class
 *
 * @author  Jerome Dochez
 * @version 
 */
public class ConnectionFactoryImplExistence extends ConnectionFactoryTest implements ConnectorCheck {


    /** <p>
     * test for the existence of the class defined in the deployment descriptors
     * connectionfactory-impl-class
     * </p>
     *
     * @paramm descriptor deployment descriptor for the rar file
     * @return result object containing the result of the individual test
     * performed
     */
    public Result check(ConnectorDescriptor descriptor) {

      Result result = getInitializedResult();
      ComponentNameConstructor compName = getVerifierContext().getComponentNameConstructor();
      if(isCCIImplemented(descriptor, result))
      {
        Class c = testConnectionFactoryImpl(descriptor, result);
        // failure are handled in the superclass
        if (c!=null) 
        {
          result.addGoodDetails(smh.getLocalString
              ("tests.componentNameConstructor",
               "For [ {0} ]",
               new Object[] {compName.toString()}));	
          result.passed(smh.getLocalString
              (getClass().getName() + ".passed",
               "The class define in the connectionfactory-impl-class tag [ {0} ] is contained in the archive.",
               new Object[] {c.getName()} ));        
        }
      }
      else
      {
        result.addNaDetails(smh.getLocalString
            ("tests.componentNameConstructor",
             "For [ {0} ]",
             new Object[] {compName.toString()}));
        result.notApplicable(smh.getLocalString
            ("com.sun.enterprise.tools.verifier.tests.connector.cci.notApp",
             "The CCI interfaces do not seem to be implemented by this resource adapter"));
      }
      return result;        
    }
}
