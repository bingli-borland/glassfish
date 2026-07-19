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


package test.artifacts;
@PayBy(PaymentMethod.CHEQUE)
public class ChequePaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment() {
        return false;
    }

}
