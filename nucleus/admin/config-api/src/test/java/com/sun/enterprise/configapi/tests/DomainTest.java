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

import com.sun.enterprise.config.serverbeans.Domain;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * Domain related tests
 *
 * @author Jerome Dochez
 */
public class DomainTest extends ConfigApiTest {

    @Test
    public void domainExist() {

        Domain domain = getHabitat().getService(Domain.class);
        assertTrue(domain != null);
    }

}
