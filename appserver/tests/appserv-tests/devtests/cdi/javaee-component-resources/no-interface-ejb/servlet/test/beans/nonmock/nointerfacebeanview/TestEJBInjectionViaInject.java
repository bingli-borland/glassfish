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


package test.beans.nonmock.nointerfacebeanview;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtInject;
import test.beans.artifacts.NoInterfaceBeanView;
import test.ejb.nointerfacebeanview.TestNoInterfaceEJB;


@RequestScoped
@InjectViaAtInject
@NoInterfaceBeanView

public class TestEJBInjectionViaInject extends TestBeanSuper {
    @Inject TestNoInterfaceEJB tnie;

    @Override
    TestNoInterfaceEJB getTestEJB() {
        return tnie;
    }


}
