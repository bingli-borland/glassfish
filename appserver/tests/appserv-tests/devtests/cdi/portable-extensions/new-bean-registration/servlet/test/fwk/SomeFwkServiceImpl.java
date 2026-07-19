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


package test.fwk;

public class SomeFwkServiceImpl implements SomeFwkServiceInterface {
    
    public SomeFwkServiceImpl(String t){
        System.out.println("SomeFrameworkClass:" + t);
    }

    @Override
    public boolean fooMethod() {
        System.out.println("SomeFwkServiceImpl::fooMethod called");
        return true;
    }

}
