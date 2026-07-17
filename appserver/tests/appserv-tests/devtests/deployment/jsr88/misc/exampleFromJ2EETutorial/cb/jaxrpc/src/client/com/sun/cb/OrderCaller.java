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


package com.sun.cb;
import javax.xml.rpc.Stub;

public class OrderCaller {

    private SupplierIF supplier;

    public OrderCaller(String endpoint) {

        try {
		    Stub stub = (Stub)(new Supplier_Impl().getSupplierIFPort());
            //stub = (SupplierIF_Stub)(new Supplier_Impl().getSupplierIFPort());
            stub._setProperty(
                javax.xml.rpc.Stub.ENDPOINT_ADDRESS_PROPERTY,
                endpoint);
            supplier = (SupplierIF) stub;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    public ConfirmationBean placeOrder(OrderBean order) {

        ConfirmationBean result = null;
        try {
            result = supplier.placeOrder(order);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return result;
    }

} // class
