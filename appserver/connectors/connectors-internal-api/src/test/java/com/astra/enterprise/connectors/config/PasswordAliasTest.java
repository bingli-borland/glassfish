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


package com.astra.enterprise.connectors.config;

import com.astra.enterprise.connectors.config.BackendPrincipal;
import org.junit.Ignore;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * @author: Bhakti Mehta
 */
public  class PasswordAliasTest extends ConfigApiTest{

    BackendPrincipal bp1  ;
    final String ALIAS_TOKEN = "ALIAS";

    @Before
    public void setup() {
        bp1 = super.getHabitat().getService(BackendPrincipal.class);
    }

    @Test
    public void passwordAttributeTest() throws NoSuchMethodException {

        String starter = "${" + ALIAS_TOKEN + "="; //no space is allowed in starter

        String password = bp1.getPassword();
        //Currently the habitat.getByContract(MasterPassword is null)
        
        assertTrue(password!=null);
        //assertTrue(!password.startsWith(starter));


    }


}
