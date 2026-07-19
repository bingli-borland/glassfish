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

import javax.enterprise.inject.Any;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;

import test.artifacts.Asynchronous;
import test.artifacts.MockPaymentProcessor;
import test.artifacts.PaymentProcessor;
import test.artifacts.Synchronous;

//Alternatives injection and test for availability of other beans via @Any Failed
public class BeanToTestAmbiguousDependencies {
    private int numberOfPaymentProcessors = 0;

    @Inject
    @Asynchronous
    @Synchronous
    private PaymentProcessor pp;

    @Inject
    public void init(@Any Instance<PaymentProcessor> payInstances) {
        for (PaymentProcessor p : payInstances) {
            System.out.println("Payment Processor #"
                    + numberOfPaymentProcessors + ":" + p);
            numberOfPaymentProcessors++;
        }
    }

    public boolean testInjection() {
        System.out.println("# of Payment processors:"
                + numberOfPaymentProcessors);
        System.out.println("mock payment procssor:" + pp);
        return (numberOfPaymentProcessors == 5)
                && (pp instanceof MockPaymentProcessor); // Async, Sync, Cheque,
                                                         // ReliableCash,
                                                         // MockPaymentProcessor
    }
}
