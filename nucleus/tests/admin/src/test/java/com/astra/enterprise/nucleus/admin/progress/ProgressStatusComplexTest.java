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

import static com.astra.enterprise.tests.utils.NucleusTestUtils.*;
import static org.testng.AssertJUnit.*;
import java.util.List;
import com.astra.enterprise.tests.utils.NucleusTestUtils;
import org.testng.annotations.Test;

/**
 *
 * @author martinmares
 */
@Test(testName="ProgressStatusComplexTest")
public class ProgressStatusComplexTest {
    
    public void executeCommandFromCommand() {
        NucleusTestUtils.NadminReturn result = nadminWithOutput("progress-exec-other");
        assertTrue(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertArrayEquals(new String[]{"Starting", "Preparing", "Parsing", 
            "Working on main part", "Cleaning", "Finished", 
            "Finishing outer command", "Finished outer command"}, ProgressMessage.uniqueMessages(prgs));
    }
    
    public void executeCommandWithSupplements() {
        NucleusTestUtils.NadminReturn result = nadminWithOutput("progress-supplement");
        assertTrue(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertArrayEquals(new String[]{"Starting", "2 seconds supplemental command",
            "Parsing", "Working on main part", "Finished",
            "3 seconds supplemental"}, ProgressMessage.uniqueMessages(prgs));
        assertTrue(prgs.size() > 10);
        assertFalse(prgs.get(4).isPercentage());
        assertTrue(prgs.get(10).isPercentage());
        assertTrue(ProgressMessage.isNonDecreasing(prgs));
    }

    // Test disabled till intermittent failures are fixed
    @Test(enabled = false)
    public void executeVeryComplexCommand() {
        NucleusTestUtils.NadminReturn result = nadminWithOutput("progress-complex");
        assertTrue(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertTrue(prgs.size() > 40);
        assertTrue(scopeCount(prgs, "complex:") >= 4);
        assertEquals(0, scopeCount(prgs, "complex.ch1:"));
        assertEquals(5, scopeCount(prgs, "complex.ch2-paral:"));
        assertEquals(4, scopeCount(prgs, "complex.ch3:"));
        assertEquals(5, scopeCount(prgs, "complex.ch1.ch11:"));
        assertEquals(6, scopeCount(prgs, "complex.ch1.ch12:"));
        assertEquals(25, scopeCount(prgs, "complex.ch2-paral.ch21:"));
        assertEquals(25, scopeCount(prgs, "complex.ch2-paral.ch22:"));
        assertEquals(25, scopeCount(prgs, "complex.ch2-paral.ch23:"));
        assertEquals(25, scopeCount(prgs, "complex.ch2-paral.ch24:"));
        assertEquals(5, scopeCount(prgs, "complex.ch3.ch31:"));
        assertEquals(5, scopeCount(prgs, "complex.ch3.ch32:"));
        assertTrue(ProgressMessage.isNonDecreasing(prgs));
    }
    
    private int scopeCount(List<ProgressMessage> prgs, String scope) {
        int result = 0;
        for (ProgressMessage prg : prgs) {
            if (scope.equals(prg.getScope())) {
                result++;
            }
        }
        return result;
    }
    
}
