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


package com.astra.enterprise.api.admin.progress;

import com.astra.enterprise.api.admin.ProgressStatus;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.BeforeClass;

/**
 *
 * @author mmares
 */
public class ProgressStatusMirroringImplTest {
    
    private DummyParent parent;
    
    public ProgressStatusMirroringImplTest() {
    }

//    @BeforeClass
//    public static void setUpClass() throws Exception {
//    }
//
//    @AfterClass
//    public static void tearDownClass() throws Exception {
//    }
    
    @Before
    public void setUp() {
        parent = new DummyParent();
    }
    
    @Test
    public void testTotalStepCount() {
        ProgressStatusMirroringImpl prog = new ProgressStatusMirroringImpl("first", parent, null);
        assertEquals(-1, prog.getTotalStepCount());
        assertEquals(0, prog.currentStepCount);
        ProgressStatus ch1 = prog.createChild("A1", 0);
        assertNotNull(ch1);
        ProgressStatus ch2 = prog.createChild("A2", 0);
        assertNotNull(ch2);
        ProgressStatus chm = prog.createChild(null, 0, 10);
        assertNotNull(chm);
        assertEquals(-1, prog.getTotalStepCount());
        assertEquals(0, prog.currentStepCount);
        ch1.setTotalStepCount(4);
        assertEquals(-1, prog.getTotalStepCount());
        assertEquals(0, prog.currentStepCount);
        ch2.setTotalStepCount(6);
        assertEquals(20, prog.getTotalStepCount());
        assertEquals(0, prog.currentStepCount);
        prog = new ProgressStatusMirroringImpl("second", parent, null);
        assertEquals(-1, prog.getTotalStepCount());
        ch1 = prog.createChild("A1", 0, 10);
        assertEquals(10, prog.getTotalStepCount());
        ch2 = prog.createChild("A2", 0);
        assertEquals(-1, prog.getTotalStepCount());
    }
    
    @Test
    public void testProgress() {
        ProgressStatusMirroringImpl prog = new ProgressStatusMirroringImpl("first", parent, null);
        ProgressStatus ch1 = prog.createChild("A1", 0);
        assertNotNull(ch1);
        ProgressStatus ch2 = prog.createChild("A2", 0);
        assertNotNull(ch2);
        assertEquals(0, prog.currentStepCount);
        parent.lastEvent = null;
        ch1.progress(1);
        assertNotNull(parent.lastEvent);
        parent.lastEvent = null;
        assertEquals(1, prog.currentStepCount);
        ch2.progress(2, "Some message");
        assertEquals(3, prog.currentStepCount);
    }
    
    @Test
    public void testComplete() {
        ProgressStatusMirroringImpl prog = new ProgressStatusMirroringImpl("first", parent, null);
        ProgressStatus ch1 = prog.createChild("A1", 0, 10);
        assertNotNull(ch1);
        ProgressStatus ch2 = prog.createChild("A2", 0, 20);
        assertNotNull(ch2);
        assertEquals(0, prog.currentStepCount);
        ch1.progress(2);
        ch2.progress(3);
        assertEquals(25, prog.getRemainingStepCount());
        assertFalse(prog.isComplete());
        assertFalse(ch1.isComplete());
        assertFalse(ch2.isComplete());
        ch2.complete();
        assertTrue(ch2.isComplete());
        assertEquals(8, prog.getRemainingStepCount());
        prog.complete();
        assertTrue(ch2.isComplete());
        assertTrue(prog.isComplete());
    }

    
}
