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

import test.artifacts.ChequePaymentProcessor;
import test.artifacts.PayBy;
import test.artifacts.PaymentMethod;
import test.artifacts.PaymentProcessor;

public class BeanToTestQualifierWithMembers {
    @Inject
    @PayBy(value = PaymentMethod.CHEQUE, comment = "Test Comment")
    PaymentProcessor pp;

    public boolean testInjection() {
        return pp instanceof ChequePaymentProcessor;
    }

}
