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


package test.beans.nonmock.local;

import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtEJB;
import test.beans.artifacts.LocalEJB;
import test.ejb.local.TestInterface;



@RequestScoped
@InjectViaAtEJB
@LocalEJB

public class TestEJBInjectionViaAtEJB extends TestBeanSuper{
    @EJB TestInterface tnie;

    @Override
    TestInterface getTestEJB() {
        return tnie;
    }

}
