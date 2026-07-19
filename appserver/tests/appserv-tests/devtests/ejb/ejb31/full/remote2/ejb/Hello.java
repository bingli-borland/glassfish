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

import javax.ejb.Remote;
import java.util.concurrent.Future;

@Remote
public interface Hello {

    String hello();

    Future<String> helloAsync();

    Future<String> asyncBlock(int seconds);

    // marked async on bean class
    void fireAndForget();
	
    Future<String> asyncThrowException(String exceptionType);

    Future<String> asyncCancel(int seconds) throws Exception;
    
    void throwException(String exceptionType);
}
