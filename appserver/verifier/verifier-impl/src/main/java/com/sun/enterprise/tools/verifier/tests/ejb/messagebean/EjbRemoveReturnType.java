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

/**
 * The Message-driven bean class must define a public ejbRemove() method with
 * a void return type
 *
 * @author  Jerome Dochez
 * @version 
 */
public class EjbRemoveReturnType extends EjbCreateReturnType {

    /**
     * <p>
     * @return the name of the method on the message bean this test applies to
     * </p>
     */
    protected String getMethodName() {
        return "ejbRemove";
    }    
}
