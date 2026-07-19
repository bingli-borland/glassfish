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


package com.sun.appserv.sqe.security.wss.annotations;


import javax.jws.WebService;
import javax.jws.WebMethod;

/**
 * FedTax WebService endpoint using the Java EE 5 annotations. 
 * Used for testing Web Services Security tests on Java EE 5 platform.
 *
 * @version 1.1  08 Aug 2005
 * @author Jagadesh Munta
 */

@WebService(
        name="Tax",
        serviceName="TaxService",
        targetNamespace="http://sun.com/appserv/sqe/security/taxws"
)
public class Tax {

    private static final double FED_TAX_RATE = 0.2;

    public Tax() {
    }

    @WebMethod(operationName="getFedTax", action="urn:GetFedTax")
    public double getFedTax(double income, double deductions) {
        return ((income -  deductions) * FED_TAX_RATE);
    }

    
}
