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


package com.astra.enterprise.nucleus.admin.progress;

import java.util.List;
import org.testng.annotations.Test;
import static com.astra.enterprise.tests.utils.NucleusTestUtils.*;
import static org.testng.AssertJUnit.*;

/**
 *
 * @author martinmares
 */
@Test(testName="ProgressStatusFailTest")
public class ProgressStatusFailTest {
    
    public void failDuringExecution() {
        NadminReturn result = nadminWithOutput("progress-fail-in-half");
        assertFalse(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertFalse(prgs.isEmpty());
        assertEquals(50, prgs.get(prgs.size() - 1).getValue());
    }
    
    public void timeout() {
        NadminReturn result = nadminWithOutput(6 * 1000, "progress-custom", "3x1", "1x8", "2x1");
        assertFalse(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertFalse(prgs.isEmpty());
        assertEquals(50, prgs.get(prgs.size() - 1).getValue());
    }
    
}
