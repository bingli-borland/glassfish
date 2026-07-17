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

import static com.astra.enterprise.soteria.test.Assert.assertDefaultAuthenticated;
import static com.astra.enterprise.soteria.test.Assert.assertDefaultNotAuthenticated;
import static com.astra.enterprise.soteria.test.ShrinkWrap.mavenWar;
import static org.junit.Assert.assertTrue;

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
public class AppSecurityContextAuthIT extends ArquillianBase {
    private static SimpleReporterAdapter stat =
            new SimpleReporterAdapter("appserv-tests");
    @Rule
    public TestWatcher reportWatcher=new ReportWatcher(stat, "Security::soteria::AppSecurityContextEJB");

    @AfterClass
    public static void printSummary(){
        stat.printSummary();
    }
    
    @Deployment(testable = false)
    public static Archive<?> createDeployment() {
        return mavenWar();
    }
    
    @Test
    public void testAuthenticatedStatus() {
        assertTrue(
            readFromServer("/servlet?name=reza")
                .contains("Authenticated with status: SUCCESS"));
    }
    
    /**
     * The name "rezax" will cause the custom authentication provider
     * to throw an auth exception, which should ultimately result in
     * a SEND_FAILURE outcome from SecurityContext.authenticate.
     */
    @Test
    public void testAuthenticatedStatusException() {
        assertTrue(
            readFromServer("/servlet?name=rezax")
                .contains("Authenticated with status: SEND_FAILURE"));
    }
    
    /**
     * The name "unknown" will cause the custom authentication provider
     * to return SEND_FAILURE, which should ultimately result in
     * a SEND_FAILURE outcome from SecurityContext.authenticate as well.
     */
    @Test
    public void testAuthenticatedStatusFail() {
        assertTrue(
            readFromServer("/servlet?name=unknown")
                .contains("Authenticated with status: SEND_FAILURE"));
    }

    @Test
    public void testAuthenticated() {
        Assert.assertAuthenticated(
                "ejb",
                "reza",
                readFromServer("/servlet?name=reza"));
    }

    @Test
    public void testContextAuthenticated() {
        Assert.assertAuthenticated(
            "context",
            "reza",
            readFromServer("/servlet?name=reza"));
    }

    @Test
    public void testContextIsCallerInRole(){
        Assert.assertAuthenticated(
                "context",
                "reza",
                readFromServer("/servlet?name=reza"), "foo", "bar");
    }

    @Test
    public void testContextAllCallers(){
        Assert.assertAuthenticatedRoles(
                "all roles",
                readFromServer("/servlet?name=reza"), "foo", "bar");
    }

    @Test
    public void testContextHasAccessToResource(){
        Assert.assertHasAccessToResource(
                "web",
                "reza",
                "/protectedServlet",
                readFromServer("/servlet?name=reza"));
    }
    
    @Test
    public void testNotAuthenticated() {
        assertDefaultNotAuthenticated(
            readFromServer("/servlet"));
    }
    
  
    

}
