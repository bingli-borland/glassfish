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

import test.artifacts.CashReliablePaymentProcessor;
import test.artifacts.PayBy;
import test.artifacts.PaymentMethod;
import test.artifacts.PaymentProcessor;
import test.artifacts.Reliable;

public class BeanToTestMultipleQualifiers {
    PaymentProcessor pp;
    @Inject
    public void init(@Reliable @PayBy(PaymentMethod.CASH) PaymentProcessor cashProcessor) {
        this.pp = cashProcessor;
    }

    public boolean testInjection() {
        return ((this.pp != null) && (this.pp instanceof CashReliablePaymentProcessor));
    }
}
