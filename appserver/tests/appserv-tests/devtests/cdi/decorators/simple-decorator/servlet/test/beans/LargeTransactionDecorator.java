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

import javax.decorator.Decorator;
import javax.decorator.Delegate;
import javax.inject.Inject;

@Decorator
public abstract class LargeTransactionDecorator implements Account {
   public static boolean withDrawCalled = false;
   public static boolean depositCalled = false;

   @Inject @Delegate 
   Account account;

   @Override
   public void withdraw(BigDecimal amount) {
       System.out.println("LargeTransactionDecorator::withdraw");
       LargeTransactionDecorator.withDrawCalled = true;
       account.withdraw(amount);
   }


   @Override
   public void deposit(BigDecimal amount){
       System.out.println("LargeTransactionDecorator::deposit");
       LargeTransactionDecorator.depositCalled = true;
       account.deposit(amount);
   }

}
