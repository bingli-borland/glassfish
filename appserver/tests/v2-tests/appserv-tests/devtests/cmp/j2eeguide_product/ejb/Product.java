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


package j2eeguide.product;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface Product extends EJBObject {
 
   public void setPrice(double price) throws RemoteException;

   public double getPrice() throws RemoteException;  

   public String getDescription() throws RemoteException;
}
