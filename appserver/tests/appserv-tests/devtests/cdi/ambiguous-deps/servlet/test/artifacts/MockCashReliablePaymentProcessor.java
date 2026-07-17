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

import javax.enterprise.inject.Alternative;


@Alternative @PayBy(value=PaymentMethod.CASH) @Reliable
//To test multiple qualifiers
//Not enabled via beans.xml
public class MockCashReliablePaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment() {
        return false;
    }

}
