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


package test.artifacts;
@Asynchronous
public class AsynchronousPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment() {
        return false;
    }

}
