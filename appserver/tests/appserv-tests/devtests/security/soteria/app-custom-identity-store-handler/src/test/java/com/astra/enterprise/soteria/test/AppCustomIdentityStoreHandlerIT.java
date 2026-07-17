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


package com.astra.enterprise.soteria.test;

import static com.astra.enterprise.soteria.test.Assert.assertAuthenticated;
import static com.astra.enterprise.soteria.test.Assert.assertDefaultNotAuthenticated;
import static com.astra.enterprise.soteria.test.Assert.assertNotAuthenticated;
import static com.astra.enterprise.soteria.test.ShrinkWrap.mavenWar;

import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.Archive;
import org.junit.Test;
import org.junit.runner.RunWith;
import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;
import org.junit.Rule;
import org.junit.AfterClass;
import org.junit.rules.TestWatcher;


@RunWith(Arquillian.class)
public class AppCustomIdentityStoreHandlerIT extends ArquillianBase {
    private static SimpleReporterAdapter stat =
            new SimpleReporterAdapter("appserv-tests");
    @Rule
    public TestWatcher reportWatcher=new ReportWatcher(stat, "Security::soteria::AppCustomIdentityStoreHandler");

    @AfterClass
    public static void printSummary(){
        stat.printSummary();
    }

    @Deployment(testable = false)
    public static Archive<?> createDeployment() {
        return mavenWar();
    }

    @Test
    public void testAuthenticated() {
        assertAuthenticated(
            "web", "reza", 
            readFromServer("/servlet?name=reza&password=secret1"),
            // Only groups from the 
            "baz");
    }

    @Test
    public void testBlacklisted() {
        assertNotAuthenticated(
            "web", "rudy", 
            readFromServer("/servlet?name=rudy&password=pw"),
            "foo", "bar");
    }

    @Test
    public void testNotAuthenticated() {
        assertDefaultNotAuthenticated(
            readFromServer("/servlet"));
    }

    @Test
    public void testNotAuthenticatedWrongName() {
        assertNotAuthenticated(
            "web", "reza", 
            readFromServer("/servlet?name=romo&password=secret1"),
            "foo", "bar", "baz");
    }

    @Test
    public void testNotAuthenticatedWrongPassword() {
        assertNotAuthenticated(
            "web", "reza", 
            readFromServer("/servlet?name=reza&password=wrongpassword"),
            "foo", "bar", "baz");
    }

}
