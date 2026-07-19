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


package com.sun.enterprise.universal.glassfish;

import java.io.File;
import java.util.Map;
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

public class ASenvPropertyReaderTest {

    public ASenvPropertyReaderTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
        installDir = new File(
            ASenvPropertyReaderTest.class.getClassLoader().getResource
            ("config/asenv.bat").getPath()).getParentFile().getParentFile();
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
        pr = new ASenvPropertyReader(installDir);
    }

    @After
    public void tearDown() {
    }

    @Test
    public void test() {
        //System.out.println(pr);
    }
    ASenvPropertyReader pr;
    private static File installDir;
}
