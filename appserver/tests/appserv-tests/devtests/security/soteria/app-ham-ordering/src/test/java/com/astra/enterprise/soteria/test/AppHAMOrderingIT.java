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


package org.glassfish.soteria.test;

import static org.glassfish.soteria.test.Assert.*;
import static org.glassfish.soteria.test.ShrinkWrap.mavenWar;
import static org.junit.Assert.assertTrue;
import org.glassfish.soteria.test.ArquillianBase;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.Archive;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.junit.Rule;
import org.junit.AfterClass;
import org.junit.rules.TestWatcher;

import com.gargoylesoftware.htmlunit.DefaultCredentialsProvider;
import com.gargoylesoftware.htmlunit.WebResponse;
import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

@RunWith(Arquillian.class)
public class AppHAMOrderingIT extends ArquillianBase {
    private static SimpleReporterAdapter stat =
            new SimpleReporterAdapter("appserv-tests");
    @Rule
    public TestWatcher reportWatcher=new ReportWatcher(stat, "Security::soteria::AppHamOrdering");

    @AfterClass
    public static void printSummary(){
      stat.printSummary();
    }
   
    @Deployment(testable = false)
    public static Archive<?> createDeployment() {
        return mavenWar();
    }

    @Test
    public void testAuthenticatedValidateRequestAndSecureResponse() {
        WebResponse response = responseFromServer("/servlet?name=reza&password=secret1");
        assertDefaultAuthenticated(response);
        assertTrue("Response did not contain correct ordering of validateRequest,secureResponse",
                response.getContentAsString().contains("OrderingList: validateRequest,doGet,secureResponse"));
    }

    @Test
    public void testAuthenticatedcleanSubject() {
        WebResponse response = responseFromServer("/servlet?name=reza&password=secret1&doLogout=True");
        assertDefaultAuthenticated(response);
        assertTrue("Response did not  correct ordering of validateRequest,secureResponse,cleanSubject",
                response.getContentAsString().contains("OrderingList: validateRequest,doGet,cleanSubject,secureResponse"));
    }

}
