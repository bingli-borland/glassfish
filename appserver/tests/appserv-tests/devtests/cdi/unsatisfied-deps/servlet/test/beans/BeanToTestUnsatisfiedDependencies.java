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

import test.artifacts.MockPaymentProcessor;
import test.artifacts.PaymentProcessor;

//Alternatives injection and test for availability of other beans via @Any Failed
public class BeanToTestUnsatisfiedDependencies {
    private int numberOfPaymentProcessors = 0;

    @Inject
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
        return (numberOfPaymentProcessors == 1) // MockPaymentProcessor
                && (pp instanceof MockPaymentProcessor); 
    }
}
