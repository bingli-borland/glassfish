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


package request;

import java.rmi.RemoteException;
import java.util.Collection;

import javax.ejb.*;


public interface Request extends EJBObject {

    public void createPart(PartRequest partRequest) throws RemoteException;

    public void addPartToBillOfMaterial(BomRequest bomRequest) throws RemoteException;

    public void createVendor(VendorRequest vendorRequest) throws RemoteException;

    public void createVendorPart(VendorPartRequest vendorPartRequest) throws RemoteException;

    public void createOrder(OrderRequest orderRequest) throws RemoteException;

    public void addLineItem(LineItemRequest lineItemRequest) throws RemoteException;

    public double getBillOfMaterialPrice(BomRequest bomRequest) throws RemoteException;

    public Double getAvgPrice() throws RemoteException;
    
    public Double getTotalPricePerVendor(VendorRequest vendorRequest) throws RemoteException;
    
    public double getOrderPrice(Integer orderId) throws RemoteException;
    
    public void adjustOrderDiscount(int adjustment) throws RemoteException;
    
    public Collection locateVendorsByPartialName(String name) throws RemoteException;

    public String reportVendorsByOrder(Integer orderId) throws RemoteException;

    public int countAllItems() throws RemoteException;

    public void removeOrder(Integer orderId) throws RemoteException;

}

