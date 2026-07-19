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

import javax.decorator.Decorator;
import javax.decorator.Delegate;
import javax.inject.Inject;

@Decorator
public abstract class TestBeanDecorator implements TestBeanInterface{
    
    public static boolean decoratorCalled = false;
    
    @Inject
    @Delegate
    @ProducedAtRuntime
    TestBeanInterface tb;

    @Override
    public String m1() {
        System.out.println("Decorator called");
        decoratorCalled = true;
        return tb.m1();
    }
    
    

}
