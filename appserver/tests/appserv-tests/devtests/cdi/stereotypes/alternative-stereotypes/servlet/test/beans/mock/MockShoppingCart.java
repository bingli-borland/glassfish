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


package test.beans.mock;

import test.beans.artifacts.MockStereotype;
import test.beans.artifacts.Preferred;
import test.beans.artifacts.Transactional;
import test.beans.nonmock.ShoppingCart;

@Preferred
@Transactional(requiresNew=true)
@MockStereotype

public class MockShoppingCart  extends ShoppingCart{
    public static boolean mockShoppingCartInvoked = false;
    
    public void addItem(String s) {
        mockShoppingCartInvoked = true;
        System.out.println("MockShoppingCart::addItem called");
        
    }

}
