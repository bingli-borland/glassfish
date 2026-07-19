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

@Transactional
//Differs from the other shopping cart in placement of annotations
@Preferred
public class SecondShoppingCart {
    @Secure
    public void checkout(){
        System.out.println("SecondShoppingCart::checkout");
    }

}
