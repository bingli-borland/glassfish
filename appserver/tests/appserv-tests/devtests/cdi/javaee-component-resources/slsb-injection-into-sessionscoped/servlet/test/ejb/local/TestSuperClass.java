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


package test.ejb.local;

import javax.enterprise.inject.Alternative;

 
//marked as Alternative, otherwise there would
//an ambiguous definition for TestLocalInterface between this
//super class and the TestLocalEJB
public @Alternative class TestSuperClass implements TestInterface{

    @Override
    public boolean m1DefinedInInterface() {
        System.out.println("local bean: m1");
        return true;
    }
    
    public boolean m2DefinedInSuperClass(){
        System.out.println("local: m2");
        return true;
    }

}
