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

import java.util.Iterator;
import java.util.List;
import static com.astra.enterprise.tests.utils.NucleusTestUtils.*;
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 *
 * @author martinmares
 */
@Test(testName="ProgressStatusSpecialTest")
public class ProgressStatusSpecialTest {
    
    public void stepBackCommand() {
        NadminReturn result = nadminWithOutput("progress-step-back");
        assertTrue(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertFalse(ProgressMessage.isNonDecreasing(prgs));
        Iterator<ProgressMessage> itr = prgs.iterator();
        while (itr.hasNext()) {
            ProgressMessage prg = itr.next();
            if (prg.getValue() >= 80) {
                break;
            }
        }
        assertTrue(itr.hasNext()); //Exist more record
        while (itr.hasNext()) {
            ProgressMessage prg = itr.next();
            assertTrue(prg.getValue() <= 80);
            if (prg.getValue() < 80) {
                break;
            }
        }
        assertTrue(itr.hasNext()); //Exist more record
        ProgressMessage prg = itr.next();
        assertTrue(prg.getValue() < 80);
    }
    
    public void doubleTotalCommand() {
        NadminReturn result = nadminWithOutput("progress-double-totals");
        assertTrue(result.returnValue);
        List<ProgressMessage> prgs = ProgressMessage.grepProgressMessages(result.out);
        assertFalse(ProgressMessage.isNonDecreasing(prgs));
    }
    
}
