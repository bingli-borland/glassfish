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


package test.beans;

import java.io.Serializable;

import javax.enterprise.context.RequestScoped;

@RequestScoped 
//Note: This is request scoped bean
public class CreditCardPaymentStrategy implements PaymentStrategy, Serializable {

    @Override
    public boolean credit(int val) {
        return false;
    }

}
