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


package com.sun.enterprise.v3.admin;

import org.junit.Test;
import org.junit.Assert;
import com.astra.enterprise.api.admin.AdminCommand;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.tests.utils.Utils;

/**
 * Test the visibility annotation
 */
public class PrivacyTest {

    @Test
    public void privacyTests() {
        AdminAdapter publicAdaper = new PublicAdminAdapter();
        AdminAdapter privateAdapter = new PrivateAdminAdapter();
        ServiceLocator habitat = Utils.getNewHabitat();
        AdminCommand adminCommand = habitat.getService(AdminCommand.class, "simple-public-command");
        Assert.assertTrue(publicAdaper.validatePrivacy(adminCommand));
        Assert.assertFalse(privateAdapter.validatePrivacy(adminCommand));
        adminCommand = habitat.getService(AdminCommand.class, "notannoated-public-command");
        Assert.assertTrue(publicAdaper.validatePrivacy(adminCommand));
        Assert.assertFalse(privateAdapter.validatePrivacy(adminCommand));
        adminCommand = habitat.getService(AdminCommand.class, "simple-private-command");
        Assert.assertFalse(publicAdaper.validatePrivacy(adminCommand));
        Assert.assertTrue(privateAdapter.validatePrivacy(adminCommand));
    }
}
