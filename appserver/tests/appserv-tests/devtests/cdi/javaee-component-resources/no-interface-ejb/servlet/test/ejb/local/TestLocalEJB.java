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

import javax.ejb.Local;
import javax.ejb.Stateless;

@Stateless
@Local(TestInterface.class)
public class TestLocalEJB extends TestSuperClass implements TestInterface {
    public boolean m3DefinedInEJB(){
        System.out.println("local ejb: m3");
        return true;
    }
}
