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


package test.beans;


@ActionStereotype
@Preferred
public class ShoppingCart  {
    
    public void addItem(String s) {
        System.out.println("ShoppingCart::addItem called");
        
    }

}
