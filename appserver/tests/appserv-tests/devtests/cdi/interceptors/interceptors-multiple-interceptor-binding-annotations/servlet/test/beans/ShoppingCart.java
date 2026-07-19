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


package test.beans;

public class ShoppingCart {
    
    @Transactional @Secure public void checkout(){
        System.out.println("ShoppingCart::checkout");
    }

}
