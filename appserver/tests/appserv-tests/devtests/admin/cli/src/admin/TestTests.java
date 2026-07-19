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
 * This class is here just for doing testing on the tests.  Normally it doesn't run
 *
 * @author wnevins
 */
public class TestTests extends AdminBaseDevTest {

    public TestTests() {
    }

    public static void main(String[] args) {
        // this calls baseclass which calls our subrun() method
        new TestTests().run();
    }

    @Override
    public String getTestName() {
        return "Testing of the Development Tests Themselves";
    }

    @Override
    protected String getTestDescription() {
        return "Tests for the Testing Framework";
    }

    @Override
    public void subrun() {
        File f = new File(".");
        System.out.println("CWD == " + f.getAbsolutePath());
        report("version", asadmin("version"));
        report("version", asadmin("version"));
        report("version", asadmin("version"));
        report("version", asadmin("version"));
        //report("fake", false);
    }
}
