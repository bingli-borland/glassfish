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


package test.ejb.slsb;
import javax.ejb.Stateless;
import javax.enterprise.context.Dependent;
import javax.inject.Named;

@Named
@Stateless
@Dependent
public class TestSLSB {

    public TestSLSB() {
    }
    
    public boolean statelessMethod1(){
        return true;
    }
 
}
