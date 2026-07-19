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

import javax.inject.Singleton;


//Simple TestBean to test CDI. 

@Singleton
public class BeanToTestTimerUse implements java.io.Serializable{
    private boolean testToCheckIfTimerInvoked = false;
    
    public void setResult(boolean val) {
        this.testToCheckIfTimerInvoked = val;
    }
    
    public boolean getResult() {
        return this.testToCheckIfTimerInvoked;
    }
  

}
