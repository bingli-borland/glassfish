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


package wls_dd.wsdl_exposed_false.endpoint;

import javax.jws.WebService;

/**
 * @author Rama Pulavarthi
 */
@WebService
public class AddNumbersImpl {
    public int addNumbers(int n1, int n2) {
        System.out.println ("Received add request for " + n1 + " and " + n2);
        return n1 + n2;
    }
}
