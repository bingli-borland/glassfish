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


package com.sun.enterprise.configapi.tests;

import org.junit.Test;
import static org.junit.Assert.assertTrue;
import com.astra.enterprise.api.admin.config.ApplicationName;
import org.jvnet.hk2.config.*;
import com.sun.enterprise.config.serverbeans.*;

import java.util.List;
import java.beans.*;

/**
 * Applications related tests
 * @author Jerome Dochez
 */
public class ApplicationsTest extends ConfigApiTest {


    public String getFileName() {
        return "DomainTest";
    }

    @Test
    public void appsExistTest() {
        Applications apps = getHabitat().getService(Applications.class);
        assertTrue(apps!=null);
    }

    @Test
    public void getModulesTest() {
        Applications apps = getHabitat().getService(Applications.class);
        List<ApplicationName> modules = apps.getModules();
        for (ApplicationName module : modules) {
            logger.fine("Module = " + module.getName());
        }
        assertTrue(modules!=null);
    }

    @Test
    public void getApplicationTest() {
        Applications apps = getHabitat().getService(Applications.class);
        Application app = apps.getApplication("simple");
        assertTrue(app != null);
    }

    /**
     * Test which is expecting an UnsupportedOperationException since we are
     * operating on a copy list of the original getModules() list.
     * 
     * @throws TransactionFailure
     */
    @Test(expected = UnsupportedOperationException.class)
    public void removalTest() throws Throwable {
        Applications apps = getHabitat().getService(Applications.class);
        try {
            ConfigSupport.apply(new SingleConfigCode<Applications>() {
                public Object run(Applications param) throws PropertyVetoException, TransactionFailure {
                    List<Application> appList = param.getApplications();
                    for (Application application : param.getApplicationsWithSnifferType("web")) {
                        assertTrue(appList.remove(application));
                    }
                    return null;
                }
            }, apps);
        } catch(TransactionFailure e) {
            // good, an exception was thrown, hopfully the right one !
            throw e.getCause();
        }
    }
}
