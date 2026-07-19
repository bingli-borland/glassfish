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

import com.astra.enterprise.jdbc.config.JdbcConnectionPool;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests the JdbcConnectionPool config bean's defaults.
 * @author Kedar Mhaswade (km@dev.java.net)
 */

public class JdbcConnectionPoolDefaultsTest extends ConfigApiTest{

    JdbcConnectionPool onlyOnePool = null;
    
    public JdbcConnectionPoolDefaultsTest() {
    }

    @Override
    public String getFileName() {
        return ("JdbcConnectionPoolDefaults"); //this is the xml to load
    }

    @Before
    public void setUp() {
        onlyOnePool = super.getHabitat().getService(JdbcConnectionPool.class);
    }

    @After
    public void tearDown() {
        onlyOnePool = null;
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    @Test
    public void testFewDefaults() {
    
        assertEquals("8", onlyOnePool.getSteadyPoolSize());
        assertEquals("32", onlyOnePool.getMaxPoolSize());
        assertEquals("false", onlyOnePool.getMatchConnections());
    }
}
