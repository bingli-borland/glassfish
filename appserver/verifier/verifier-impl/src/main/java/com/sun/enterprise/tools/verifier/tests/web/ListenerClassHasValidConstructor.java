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

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.logging.Level;

import com.sun.enterprise.tools.verifier.Result;

/** 
 * Listener class must implement a no arg constructor.
 * Verify that the Listener class implements a no arg constructor.
 *
 * @author Jerome Dochez
 * @version 1.0
 */
public class ListenerClassHasValidConstructor extends ListenerClass implements WebCheck {
    /**
     * <p>
     * Run the verifier test against a declared individual listener class
     * </p>
     *
     * @param result is used to put the test results in
     * @param listenerClass is the individual listener class object to test
     * @return true if the test pass
     */                
    protected boolean runIndividualListenerTest(Result result, Class listenerClass) {
        
        boolean validConstructor = false;
        boolean foundIt = false;
        
        if (listenerClass == null) 
            return false;
        
        // walk up the class tree 
        do {
            Constructor[] constructors = listenerClass.getDeclaredConstructors();
            for (int i = 0; i < constructors.length; i++) {
                logger.log(Level.FINE, getClass().getName() + ".debug",
                        new Object[] {constructors[i].toString()});
                Class[] parameters = constructors[i].getParameterTypes();
                if (parameters.length == 0) {
                    if (Modifier.isPublic(constructors[i].getModifiers())) {
                        validConstructor=true;
                    } else {
                        validConstructor=false;
                    }
                    foundIt = true;
                    break;
                }
            }
        } while ((!foundIt) && ((listenerClass=listenerClass.getSuperclass()) != null));
        
        if (validConstructor) {
	   
            result.addGoodDetails(smh.getLocalString
                (getClass().getName() + ".passed",
                    "Listener class [ {0} ] implements a valid constructor.",
                    new Object[] {listenerClass.getName()}));
        } else {
	 
            result.addErrorDetails(smh.getLocalString
                (getClass().getName() + ".failed",
                 "Error: Listener class [ {0} ] does not implement a valid constructor.",
                 new Object[] {listenerClass.getName()}));
        }   
        return validConstructor;
    }
}
