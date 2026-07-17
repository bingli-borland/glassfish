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


package test.fwk;

public class SomeFwkServiceImpl implements SomeFwkService {
    
    public SomeFwkServiceImpl(){
        System.out.println("SomeFrameworkClass:");
    }

    @Override
    public boolean fooMethod() {
        System.out.println("SomeFwkServiceImpl::fooMethod called");
        return true;
    }

}
