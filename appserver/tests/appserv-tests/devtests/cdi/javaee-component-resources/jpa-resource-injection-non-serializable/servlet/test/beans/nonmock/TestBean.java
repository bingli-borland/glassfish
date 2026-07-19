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

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityManager;

import test.beans.TestBeanInterface;
import test.beans.artifacts.Preferred;
import test.beans.artifacts.TestDatabase;


@SessionScoped //a passivating scope
@Preferred
public class TestBean implements TestBeanInterface, Serializable{
    public static boolean testBeanInvoked = false;
    
    @Inject @TestDatabase 
    EntityManagerFactory emf;

	//Inject a non-serializable resource
    @Inject @TestDatabase
    EntityManager em;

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
        String s = (emf==null ? "typesafe injection into testbean of EntityManagerFactory failed" : "");
        s += (em == null ? "typesafe injection of EntityManager into testbean failed":"");
        return s;
    }

}
