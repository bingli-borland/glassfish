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

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.persistence.EntityManagerFactory;

import test.beans.TestBeanInterface;
import test.beans.artifacts.Preferred;
import test.beans.artifacts.ProducedViaProducerMethod;
import test.beans.artifacts.ProducedViaStaticField;
import test.beans.artifacts.TestDatabase;


@RequestScoped
@Preferred
public class TestBean implements TestBeanInterface{
    public static boolean testBeanInvoked = false;
    
    @Inject @ProducedViaProducerMethod 
    EntityManagerFactory emf;

    @Override
    public void m1() {
        testBeanInvoked = true;
        System.out.println("TestBean::m1 called");
    }

    @Override
    public void m2() {
        System.out.println("TestBean::m2 called");
    }

    @Override
    public String testDatasourceInjection() {
        return (emf==null ? "typesafe injection into testbean failed" : "");
    }

}
