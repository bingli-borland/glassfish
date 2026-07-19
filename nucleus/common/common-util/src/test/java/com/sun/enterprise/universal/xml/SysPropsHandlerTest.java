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


package com.sun.enterprise.universal.xml;

import com.sun.enterprise.universal.xml.SysPropsHandler.Type;
import java.util.Map;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Byron Nevins
 */
public class SysPropsHandlerTest {

    public SysPropsHandlerTest() {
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
     * Test of getCombinedSysProps method, of class SysPropsHandler.
     */
    @Test
    public void exercise() {
        System.out.println("exercise SysPropsHndler");
        SysPropsHandler instance = new SysPropsHandler();
        instance.add(Type.SERVER, "test", "from-server");
        instance.add(Type.CLUSTER, "test", "from-cluster");
        instance.add(Type.CONFIG, "test", "from-config");
        instance.add(Type.DOMAIN, "test", "from-domain");
        Map<String, String> map = instance.getCombinedSysProps();
        assertTrue(map.size() == 1);
        assertTrue(map.get("test").equals("from-server"));

        instance.add(Type.CLUSTER, "test2", "from-cluster");
        instance.add(Type.CONFIG, "test2", "from-config");
        instance.add(Type.DOMAIN, "test2", "from-domain");

        instance.add(Type.CONFIG, "test3", "from-config");
        instance.add(Type.DOMAIN, "test3", "from-domain");

        instance.add(Type.DOMAIN, "test4", "from-domain");

        map = instance.getCombinedSysProps();

        assertTrue(map.size() == 4);
        assertTrue(map.get("test").equals("from-server"));
        assertTrue(map.get("test2").equals("from-cluster"));
        assertTrue(map.get("test3").equals("from-config"));
        assertTrue(map.get("test4").equals("from-domain"));
    }
}
