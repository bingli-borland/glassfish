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
/*
 * Test get-client-stubs command.
 * @author Mukesh Kumawat
 */
public class ClientStubsTests extends AdminBaseDevTest {
    private static final String DOMAIN_NAME = "clientstubtest";

    private void runTests() {
        getClientStubsNegative();
    }

    private void getClientStubsNegative() {
        final String st = "get-client-stub";
        final String appName = "foo";
        final String path = ".";
        AsadminReturn ret = asadminWithOutput("get-client-stubs", "--appname", appName, path);
        if (!ret.returnValue) {
            writeFailure();
        }
    }

    @Override
    protected String getTestDescription() {
        return "Tests Client-Stub Commands";
    }

    public static void main(String[] args) {
        new ClientStubsTests().runTests();
    }
}
