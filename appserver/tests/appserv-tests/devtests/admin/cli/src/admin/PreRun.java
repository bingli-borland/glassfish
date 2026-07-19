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
/**
 * This class is here just for doing things ONE time before the rest.
 * Remember that ant  creates a new JVM for every test class!
 *
 * @author wnevins
 */
public class PreRun extends AdminBaseDevTest {

    public PreRun() {
    }

    public static void main(String[] args) {
        // this calls baseclass which calls our subrun() method
        new PreRun().run();
    }

    @Override
    public String getTestName() {
        return "Pre Run";
    }

    @Override
    protected String getTestDescription() {
        return "Pre Run";
    }

    @Override
    public void subrun() {
        TestUtils.resetErrorFile();
        String dir = System.getProperty("user.home");
        System.out.println("The current working directory is " + dir);
        dir = dir.replace('\\', '_').replace('/', '_');
        report("HOME IS__" + dir, true);
        report("reset error file", true);
    }
}
