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
