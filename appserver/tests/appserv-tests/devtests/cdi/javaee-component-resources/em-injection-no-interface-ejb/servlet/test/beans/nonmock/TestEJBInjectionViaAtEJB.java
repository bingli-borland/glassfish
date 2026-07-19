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


package test.beans.nonmock;

import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtEJB;
import test.ejb.TestNoInterfaceEJB;


@RequestScoped
@InjectViaAtEJB
@Named
public class TestEJBInjectionViaAtEJB extends TestBeanSuper{
    @EJB TestNoInterfaceEJB tnie;

    @Override
    TestNoInterfaceEJB getTestEJB() {
        return tnie;
    }

}
