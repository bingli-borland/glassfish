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


package wls_dd.service_endpoint_address.client;

import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

import javax.xml.ws.WebServiceRef;

/**
 * @author Rama Pulavarthi
 */
public class Client {

        private static SimpleReporterAdapter stat =
                new SimpleReporterAdapter("appserv-tests");

        @WebServiceRef
        static AddNumbersImplService service;

        public static void main(String[] args) {
	        stat.addDescription("wls_dd.service_endpoint_address");
            Client client = new Client();
            client.runTest();
            stat.printSummary("wls_dd.service_endpoint_address");
        }

    public void runTest() {
        try {
            AddNumbersImpl port = service.getAddNumbersImplPort();
            int ret = port.addNumbers(2222, 1234);
            if (ret != (2222 + 1234)) {
                System.out.println("Unexpected add result " + ret);
                stat.addStatus("wls_dd.service_endpoint_address", stat.FAIL);
                return;
            }
            System.out.println(ret);
            stat.addStatus("wls_dd.service_endpoint_address", stat.PASS);
        } catch (Exception e) {
            e.printStackTrace();
            stat.addStatus("wls_dd.service_endpoint_address", stat.FAIL);
        }
    }


}

