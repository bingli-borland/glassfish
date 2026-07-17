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

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import test.beans.artifacts.InjectViaAtInject;
import test.beans.artifacts.LocalEJB;
import test.ejb.local.TestInterface;


@RequestScoped
@InjectViaAtInject
@LocalEJB

public class TestEJBInjectionViaInject extends TestBeanSuper {
    @Inject TestInterface tnie;

    @Override
    TestInterface getTestEJB() {
        return tnie;
    }


}
