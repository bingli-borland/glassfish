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


import javax.inject.Inject;
public class TestBean {
 
    //This should use the int chosen in BeanToTestQualiferInProducerMethods 
    @Inject int rng;
    
    public boolean testProducerMethod(){
        return rng <= 100;
    }
}
