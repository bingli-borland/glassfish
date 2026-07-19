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


package com.astra.enterprise.jdbc.config;

import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Resource;
import com.sun.enterprise.config.serverbeans.Resources;

import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.jdbc.config.JdbcResource;
import org.junit.Test;
import static org.junit.Assert.*;
import org.jvnet.hk2.config.TransactionFailure;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;

import java.beans.PropertyVetoException;

public class ConcurrentModificationsTest extends ConfigApiTest{

    /**
     * Returns the file name without the .xml extension to load the test configuration
     * from. By default, it's the name of the TestClass.
     *
     * @return the configuration file name
     */
    public String getFileName() {
        return "DomainTest";
    }

    @Test(expected= TransactionFailure.class)
    public void collectionTest() throws TransactionFailure {

        ServiceLocator habitat = super.getHabitat();
        final Resources resources = habitat.<Domain>getService(Domain.class).getResources();
        assertTrue(resources!=null);

        ConfigSupport.apply(new SingleConfigCode<Resources>() {

            public Object run(Resources writeableResources) throws PropertyVetoException, TransactionFailure {

                assertTrue(writeableResources!=null);
                JdbcResource newResource = writeableResources.createChild(JdbcResource.class);
                newResource.setJndiName("foo");
                newResource.setDescription("Random ");
                newResource.setPoolName("bar");
                newResource.setEnabled("true");
                writeableResources.getResources().add(newResource);

                // now let's check I have my copy...
                boolean found=false;
                for (Resource resource : writeableResources.getResources()) {
                    if (resource instanceof JdbcResource) {
                        JdbcResource jdbc = (JdbcResource) resource;
                        if (jdbc.getJndiName().equals("foo")) {
                            found = true;
                            break;
                        }
                    }
                }
                assertTrue(found);

                // now let's check that my readonly copy does not see it...
                boolean shouldNot = false;
                for (Resource resource : resources.getResources()) {
                    if (resource instanceof JdbcResource) {
                        JdbcResource jdbc = (JdbcResource) resource;
                        if (jdbc.getJndiName().equals("foo")) {
                            shouldNot = true;
                            break;
                        }
                    }
                }
                assertFalse(shouldNot);

                // now I am throwing a transaction failure since I don't care about saving it
                throw new TransactionFailure("Test passed", null);
            }        
        },resources);
    }
}
