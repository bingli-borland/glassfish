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

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtInject;
import test.ejb.TestNoInterfaceEJB;


@RequestScoped
@InjectViaAtInject
@Named
public class TestEJBInjectionViaInject extends TestBeanSuper {
    @Inject TestNoInterfaceEJB tnie;

    @Override
    TestNoInterfaceEJB getTestEJB() {
        return tnie;
    }


}
