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


package test.beans;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

@RequestScoped
public class TestRequestScopedBean {

    @Inject
    private TestDependentScopedBean tdsb;
    
    public TestDependentScopedBean getDependentScopedBean(){
        return this.tdsb;
    }
}
