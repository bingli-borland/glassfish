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


package com.sun.enterprise.util;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author bnevins
 */
public class StringUtilsTest {

    public StringUtilsTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of removeEnclosingQuotes method, of class StringUtils.
     */
    @Test
    public void removeEnclosingQuotes() {
        String a = "\"hello\"";
        String b = "'hello'";
        String c = "\"hello'";
        String d = "\"\"hello";
        
        assertEquals(StringUtils.removeEnclosingQuotes(a), "hello");
        assertEquals(StringUtils.removeEnclosingQuotes(b), "hello");
        assertEquals(StringUtils.removeEnclosingQuotes(c), "\"hello\'");
        assertEquals(StringUtils.removeEnclosingQuotes(d), "\"\"hello");
        assertEquals(StringUtils.removeEnclosingQuotes("\""), "\"");
        assertEquals(StringUtils.removeEnclosingQuotes("'"), "'");
        assertEquals(StringUtils.removeEnclosingQuotes("''"), "");
        assertEquals(StringUtils.removeEnclosingQuotes("\"\""), "");
        assertEquals(StringUtils.removeEnclosingQuotes(""), "");
        assertNull(StringUtils.removeEnclosingQuotes(null));
        
    }
}
