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
import test.artifacts.UnproxyableType;

//Alternatives injection and test for availability of other beans via @Any
public class BeanToTestProgrammaticLookup {
    private int numberOfPaymentProcessors = 0;
    private int numberOfUnproxyableTypes = 0;

    @Inject
    @Asynchronous
    @Synchronous
    private PaymentProcessor pp;

    @Inject
    public void initPaymentProcessors(
            @Any Instance<PaymentProcessor> payInstances) {
        for (PaymentProcessor p : payInstances) {
            System.out.println("Payment Processor #"
                    + numberOfPaymentProcessors + ":" + p);
            numberOfPaymentProcessors++;
        }
    }

    @Inject
    public void initUnproxyableTypes(
            @Any Instance<UnproxyableType> unproxyableTypes) {
        for (UnproxyableType p : unproxyableTypes) {
            System.out.println("UnproxyableType #" + numberOfUnproxyableTypes
                    + ":" + p);
            numberOfUnproxyableTypes++;
        }
    }

    public boolean testInjection() {
        System.out.println("# of Payment processors:"
                + numberOfPaymentProcessors);
        System.out.println("# of Unproxyable types:"
                + numberOfUnproxyableTypes);
        System.out.println("mock payment procssor:" + pp);
        
        return (numberOfPaymentProcessors == 5)
        // Async, Sync, Cheque,
                // ReliableCash,
                // MockPaymentProcessor
                && (numberOfUnproxyableTypes == 2)
                // UnproxyableFinalClass
                // UnproxyableTypeWithNoPublicNullConstructor
                && (pp instanceof MockPaymentProcessor);
    }
}
