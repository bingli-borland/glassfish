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


@Transactional(requiresNew=true)
@Preferred
public class ShoppingCart  {
    
    public void addItem(String s) {
        System.out.println("ShoppingCart::addItem called");
        
    }

}
