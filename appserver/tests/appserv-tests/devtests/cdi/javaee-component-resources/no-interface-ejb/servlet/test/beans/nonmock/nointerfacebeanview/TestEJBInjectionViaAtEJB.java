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


package test.beans.nonmock.nointerfacebeanview;

import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtEJB;
import test.beans.artifacts.NoInterfaceBeanView;
import test.ejb.nointerfacebeanview.TestNoInterfaceEJB;


@RequestScoped
@InjectViaAtEJB
@NoInterfaceBeanView

public class TestEJBInjectionViaAtEJB extends TestBeanSuper{
    @EJB TestNoInterfaceEJB tnie;

    public TestEJBInjectionViaAtEJB() {
        new Throwable().printStackTrace();
    }
    @Override
    TestNoInterfaceEJB getTestEJB() {
        return tnie;
    }

}
