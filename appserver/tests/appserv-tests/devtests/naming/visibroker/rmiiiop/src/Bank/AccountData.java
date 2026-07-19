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


package Bank;

public class AccountData implements java.io.Serializable {
  private String name;
  private float balance;
  public AccountData(String name, float balance) {
    this.name = name;
    this.balance = balance;
  }
  public String getName() {
    return name;
  }
  public float getBalance() {
    return balance;
  }
}
