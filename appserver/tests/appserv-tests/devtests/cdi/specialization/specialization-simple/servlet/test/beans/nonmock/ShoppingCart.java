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


package test.beans.nonmock;

import test.beans.artifacts.Preferred;
import test.beans.artifacts.Transactional;


@Preferred //This qualifier would be inherited by a @Specializes sub-class.
@Transactional(requiresNew=true)
public class ShoppingCart  {
    public static boolean shoppingCartInvoked = false;

    public void addItem(String s) {
        shoppingCartInvoked = true;
        System.out.println("ShoppingCart::addItem called");
        
    }

}
