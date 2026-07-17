/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package test.ejb.nointerfacebeanview;

import javax.enterprise.inject.Alternative;

 
public class TestSuperClass implements TestInterface{

    @Override
    public boolean m1DefinedInInterface() {
        System.out.println("no interface bean: m1");
        return true;
    }
    
    public boolean m2DefinedInSuperClass(){
        System.out.println("no interface bean: m2");
        return true;
    }

}
