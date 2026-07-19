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
import static org.junit.Assert.*;
import org.jvnet.hk2.config.TransactionFailure;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import com.astra.enterprise.api.admin.config.ApplicationName;
import com.sun.enterprise.config.serverbeans.Applications;
import com.sun.enterprise.config.serverbeans.Application;

import java.util.List;
import java.beans.PropertyVetoException;
import com.astra.enterprise.api.admin.config.ApplicationName;

/**
 * User: Jerome Dochez
 * Date: Apr 8, 2008
 * Time: 9:45:21 PM
 */
public class CollectionsAccessTest extends ConfigApiTest  {


    public String getFileName() {
        return "DomainTest";
    }

    @Test(expected=IllegalStateException.class)
    public void unprotectedAccess() throws IllegalStateException {
        Applications apps = getHabitat().getService(Applications.class);
        assertTrue(apps!=null);
        apps.getModules().add(null);
    }

    @Test(expected= TransactionFailure.class)
    public void semiProtectedTest() throws TransactionFailure {
        final Applications apps = getHabitat().getService(Applications.class);
        assertTrue(apps!=null);
        ConfigSupport.apply(new SingleConfigCode<Applications>() {
            public Object run(Applications param) throws PropertyVetoException, TransactionFailure {
                // this is the bug, we should not get the list from apps but from param.
                List<ApplicationName> modules = apps.getModules();
                Application m = param.createChild(Application.class);
                modules.add(m); // should throw an exception
                return m;
            }
        }, apps);
    }

    @Test
    public void protectedTest() throws TransactionFailure {
        final Applications apps = getHabitat().getService(Applications.class);
        assertTrue(apps!=null);
        ConfigSupport.apply(new SingleConfigCode<Applications>() {
            public Object run(Applications param) throws PropertyVetoException, TransactionFailure {
                List<ApplicationName> modules = param.getModules();
                Application m = param.createChild(Application.class);
                m.setName( "ejb-test" );
                m.setLocation("test-location");
                m.setObjectType("ejb");
                modules.add(m);
                modules.remove(m);
                return m;
            }
        }, apps);
    }    
}

