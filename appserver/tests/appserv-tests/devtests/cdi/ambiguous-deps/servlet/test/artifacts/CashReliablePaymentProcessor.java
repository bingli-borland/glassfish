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
@PayBy(value=PaymentMethod.CASH) @Reliable
//To test multiple qualifiers
public class CashReliablePaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment() {
        return false;
    }

}
