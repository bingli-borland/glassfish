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
public class AppMultipleStoreBackupIT extends ArquillianBase {
    private static SimpleReporterAdapter stat =
            new SimpleReporterAdapter("appserv-tests");
    @Rule
    public TestWatcher reportWatcher=new ReportWatcher(stat, "Security::soteria::AppMultipleStoreBackup");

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
        assertDefaultAuthenticated(
            readFromServer("/servlet?name=reza&password=secret1"));
    }
    
    @Test
    public void testAuthenticatedBackupPassword() {
        // This will first try the initial store which will fail, then
        // tries the second store, which should succeeded. The user 
        // is present in both stores but with different passwords.
        assertDefaultAuthenticated(
            readFromServer("/servlet?name=reza&password=secret2"));
    }
    
    @Test
    public void testAuthenticatedBackupUser() {
        // This will first try the initial store which will fail, then
        // tries the second store, which should succeeded. The user 
        // is only present in the second store.
        Assert.assertAuthenticated(
            "web", "alex",
            readFromServer("/servlet?name=alex&password=verysecret"));
    }
    
    @Test
    public void testNotAuthenticated() {
        assertDefaultNotAuthenticated(
            readFromServer("/servlet"));
    }
    
    @Test
    public void testNotAuthenticatedWrongName() {
        assertDefaultNotAuthenticated(
            readFromServer("/servlet?name=romo&password=secret1"));
    }
    
    @Test
    public void testNotAuthenticatedWrongPassword() {
        assertDefaultNotAuthenticated(
            readFromServer("/servlet?name=reza&password=wrongpassword"));
    }

}
