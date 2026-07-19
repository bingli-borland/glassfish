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

import java.math.BigDecimal;

public class TestAccount implements Account {
    BigDecimal currentBal = new BigDecimal(100);

    @Override
    public void deposit(BigDecimal amount) {
        System.out.println("TestAccount::deposit+" + amount);
        
        //get a bonus of 5
        currentBal = currentBal.add(amount.add(new BigDecimal(5)));
        System.out.println("new bal:" + currentBal);
    }

    @Override
    public BigDecimal getBalance() {
        System.out.println("TestAccount::getBalance");
        return currentBal;
    }

    @Override
    public String getOwner() {
        return "test user";
    }

    @Override
    public void withdraw(BigDecimal amount) {
        System.out.println("TestAccount::withdraw-" + amount);
        currentBal = currentBal.subtract(amount);
        System.out.println("new bal:" + currentBal);
    }

}
