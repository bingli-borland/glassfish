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


package gf_dd.endpoint_address_uri.client;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

import javax.xml.ws.WebServiceRef;

/**
 * @author Rama Pulavarthi
 */
public class Client {

    private static SimpleReporterAdapter stat = new SimpleReporterAdapter("appserv-tests");
    @WebServiceRef
    static AddNumbersImplService service;

    public static void main(String[] args) {
        stat.addDescription("gf_dd.endpoint_address_uri");
        Client client = new Client();
        client.runTest();
        stat.printSummary("gf_dd.endpoint_address_uri");
    }

    public void runTest() {
        try {
            AddNumbersImpl port = service.getAddNumbersImplPort();
            int ret = port.addNumbers(4321, 1234);
            if (ret != (4321 + 1234)) {
                System.out.println("Unexpected add result " + ret);
                stat.addStatus("gf_dd.endpoint_address_uri", stat.FAIL);
                return;
            }
            System.out.println(ret);
            stat.addStatus("gf_dd.endpoint_address_uri", stat.PASS);
        } catch (Exception e) {
            e.printStackTrace();
            stat.addStatus("gf_dd.endpoint_address_uri", stat.FAIL);
        }
    }
}
