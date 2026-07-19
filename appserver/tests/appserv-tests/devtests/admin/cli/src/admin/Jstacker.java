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


package admin;

import java.io.*;
import java.net.*;

/**
 * This class is here for dumping threads for all running JVMs
 *
 * @author wnevins
 */
public class Jstacker extends AdminBaseDevTest {

    public Jstacker() {
    }

    public static void main(String[] args) {
        // this calls baseclass which calls our subrun() method
        new Jstacker().run();
    }

    @Override
    public String getTestName() {
        return "Dump Stacks of all JVMs -- if there are errors.";
    }

    @Override
    protected String getTestDescription() {
        return "Dump Stacks of all JVMs -- if there are errors.";
    }

    @Override
    public void subrun() {
        if (TestUtils.resetErrorFile()) {
            report("STACK TRACES WERE DUMPED", true);
            TestUtils.writeCommandToDebugLog(com.sun.enterprise.universal.process.Jstack.getDump());
        }
        else
            report("NO STACK TRACES DUMPED", true);

    }
}
