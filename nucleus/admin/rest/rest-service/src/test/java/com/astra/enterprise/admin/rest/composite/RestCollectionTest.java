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


package com.astra.enterprise.admin.rest.composite;

import com.astra.enterprise.admin.rest.composite.metadata.RestModelMetadata;
import java.util.Map;
import java.util.Set;
import static org.testng.AssertJUnit.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author jdlee
 */
public class RestCollectionTest {
    private RestCollection<TestModel> rc;

    @BeforeMethod(alwaysRun=true)
    public void setUp() {
        rc = new RestCollection();
    }

    @Test
    public void testAdd() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.size());
        assertFalse(rc.isEmpty());
    }

    @Test
    public void testGet() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);

        RestModel<TestModel> rm = rc.get("1");
        assertEquals(tm, rm);
    }

    @Test
    public void testRemove() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.size());
        assertFalse(rc.isEmpty());
        rc.remove("1");
        assertEquals(0, rc.size());
        assertTrue(rc.isEmpty());
    }

    @Test
    public void testContainsKey() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.size());
        assertFalse(rc.isEmpty());
        assertTrue(rc.containsKey("1"));
    }

    @Test
    public void testContainsValue() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.size());
        assertTrue(rc.containsValue(tm));
    }

    @Test
    public void testClear() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.size());
        rc.clear();
        assertEquals(0, rc.size());
        assertTrue(rc.isEmpty());
    }

    @Test
    public void testGetKeySet() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertTrue(rc.keySet().contains(new RestModelMetadata("1")));
    }

    @Test
    public void testGetValues() throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);

        rc.put("1", tm);
        assertEquals(1, rc.values().size());
    }

    @Test
    public void testEntrySet()  throws Exception {
        TestModel tm = CompositeUtil.instance().getModel(TestModel.class);
        assertNotNull(tm);
        tm.setName("one");
        rc.put("1", tm);
        tm = CompositeUtil.instance().getModel(TestModel.class);
        tm.setName("two");
        rc.put("2", tm);

        Set<Map.Entry<RestModelMetadata, TestModel>> entries = rc.entrySet();
        assertEquals(2, entries.size());
        // Test contents...
    }

    public interface TestModel extends RestModel {
        public String getName();
        public void setName(String name);
    }
}
