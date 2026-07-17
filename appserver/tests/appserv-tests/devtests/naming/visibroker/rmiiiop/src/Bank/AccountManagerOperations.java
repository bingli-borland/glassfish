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


package Bank;

public interface AccountManagerOperations {
  Account create(AccountData data);
  Account get (String name);
  java.util.Hashtable getAccounts();
}
