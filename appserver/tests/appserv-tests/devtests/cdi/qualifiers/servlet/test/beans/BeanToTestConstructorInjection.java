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

import javax.inject.Inject;

import test.artifacts.Asynchronous;
import test.artifacts.AsynchronousPaymentProcessor;
import test.artifacts.PaymentProcessor;
import test.artifacts.Synchronous;
import test.artifacts.SynchronousPaymentProcessor;


public class BeanToTestConstructorInjection {
    private PaymentProcessor syncPay;
    private PaymentProcessor asyncPay;
    
    @Inject
    public BeanToTestConstructorInjection(@Synchronous PaymentProcessor syncPay,
            @Asynchronous PaymentProcessor asyncPay) {
        this.syncPay = syncPay;
        this.asyncPay = asyncPay;
    }
    
    public boolean testInjection(){
        return (syncPay instanceof SynchronousPaymentProcessor &&
        asyncPay instanceof AsynchronousPaymentProcessor);
    }

}
