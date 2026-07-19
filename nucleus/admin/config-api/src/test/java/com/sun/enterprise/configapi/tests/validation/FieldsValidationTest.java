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


package com.sun.enterprise.configapi.tests.validation;

import com.sun.enterprise.config.serverbeans.AdminService;
import com.sun.enterprise.configapi.tests.ConfigApiTest;
import junit.framework.Assert;
import org.junit.Test;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.SingleConfigCode;
import org.jvnet.hk2.config.TransactionFailure;

import javax.validation.ConstraintViolationException;
import java.beans.PropertyVetoException;

/**
 * Test Field validation
 */

public class FieldsValidationTest extends ConfigApiTest {

    public String getFileName() {
        return "DomainTest";
    }    

    @Test
    public void testNotNullField() {
        AdminService admin = super.getHabitat().getService(AdminService.class);
        Assert.assertNotNull(admin);
        try {
            ConfigSupport.apply(new SingleConfigCode<AdminService>() {
                @Override
                public Object run(AdminService wAdmin) throws PropertyVetoException, TransactionFailure {
                    wAdmin.setDasConfig(null);
                    return null;
                }
            }, admin);
            Assert.fail("Exception not raised when setting a @NotNull annotated field with null");
        } catch(TransactionFailure e) {
            if (e.getCause()!=null) {
                Assert.assertTrue(e.getCause() instanceof ConstraintViolationException);
            }
        }
    }
}
