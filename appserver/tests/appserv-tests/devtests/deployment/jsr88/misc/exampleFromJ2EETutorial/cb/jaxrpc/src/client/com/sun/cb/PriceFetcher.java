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


package com.sun.cb;

public final class PriceFetcher {

    public static final PriceListBean getPriceList(String endpoint) {

        PriceListBean result = null;
    
        try {
            SupplierIF_Stub stub =
                (SupplierIF_Stub)(new Supplier_Impl().getSupplierIFPort());
            stub._setProperty(
                javax.xml.rpc.Stub.ENDPOINT_ADDRESS_PROPERTY,
                endpoint);
            result = stub.getPriceList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    
        return result;

    } // getPriceList    

} // class
