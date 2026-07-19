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


package samples.ejb.subclassing.ejb;

import javax.ejb.EJBLocalObject;
import java.rmi.RemoteException;

public interface Customer extends EJBLocalObject
{
  public String getLastName() ;

  public String getFirstName() ;

  public String getAddress1() ;

  public String getAddress2() ;

  public String getCity() ;

  public String getState() ;

  public String getZipCode() ;

  public String getSSN() ;

  public long getSavingsBalance() ;

  public long getCheckingBalance() ;

  public void doCredit(long amount, String accountType) ;

  public void doDebit(long amount, String accountType) ;

}

  
