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


package ejb;

import javax.ejb.Remote;

import entity.Customer;

@Remote public interface Test {

    // Insert Customer and Orders
    public String testInsert();

    // Verify that all are inserted
    public String verifyInsert();

    public Customer findCustomer(String name);

    // Remove Customer and Orders
    public String testDelete(String name);

    // Verify that all are removed
    public String verifyDelete();

}
