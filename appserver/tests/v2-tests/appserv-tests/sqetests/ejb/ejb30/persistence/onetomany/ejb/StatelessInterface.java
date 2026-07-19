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


package pe.ejb.ejb30.persistence.toplinksample.ejb;

import java.util.*;

public interface StatelessInterface{

    public String getMessage();
    public void setMessage(String msg);
    public void setUp();
    public void cleanUp();
    public List getCustomers(String name, String city);
    public List getAllCustomers();
    public List getAllItemsByName();
    public List getAllOrdersByItem();
    public Collection getCustomerOrders(int custId);

}
