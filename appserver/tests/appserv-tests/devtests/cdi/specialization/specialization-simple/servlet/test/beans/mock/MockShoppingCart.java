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

import javax.enterprise.inject.Specializes;

import test.beans.artifacts.MockStereotype;
import test.beans.artifacts.Transactional;
import test.beans.nonmock.ShoppingCart;


@MockStereotype
@Specializes
@Transactional(requiresNew=true)
//This alternative (via MockStereotype) does not specify Preferred
//qualifier, but since it specializes ShoppingCart, it 
//gets ShoppingCart's qualifers etc
//Interceptors are not inherited and so we need to specify Transactional
//explicitly
public class MockShoppingCart  extends ShoppingCart{
    public static boolean mockShoppingCartInvoked = false;
    
    public void addItem(String s) {
        mockShoppingCartInvoked = true;
        System.out.println("MockShoppingCart::addItem called");
        
    }

}
