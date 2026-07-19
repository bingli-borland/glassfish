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

public interface Account {

    public BigDecimal getBalance();

    public String getOwner();

    public void withdraw(BigDecimal amount);

    public void deposit(BigDecimal amount);

 }
