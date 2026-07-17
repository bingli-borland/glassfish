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


package com.acme;

import javax.ejb.*;
import java.util.concurrent.*;

@Remote
public interface RemoteAsync {

    void startTest();

    void fireAndForget();
    
    public int getFireAndForgetCount();

    Future<String> helloAsync();

    Future<Integer> processAsync(int sleepInterval, int numIntervals) 
	throws Exception;

	

}
