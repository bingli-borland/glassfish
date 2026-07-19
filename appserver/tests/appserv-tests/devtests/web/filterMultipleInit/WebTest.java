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


import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;
import com.sun.ejte.ccl.reporter.*;

/*
 * Unit test for
 *
 *  https://glassfish.dev.java.net/issues/show_bug.cgi?id=11979
 *  ("Filter.init() called twice")
 */
public class WebTest {

    private static final String TEST_NAME =
        "filter-multiple-init";

    private static SimpleReporterAdapter stat =
        new SimpleReporterAdapter("appserv-tests");

    private String host;
    private String port;
    private String contextRoot;

    public WebTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }
    
    public static void main(String[] args) {

        stat.addDescription("Unit test for IT 11979");
        final WebTest webTest = new WebTest(args);

        try {
            ExecutorService exService = Executors.newFixedThreadPool(3);
            List<Callable<Boolean>> tasks = new ArrayList<Callable<Boolean>>();
            tasks.add(new Callable<Boolean>() {
                public Boolean call() throws Exception {
                    return webTest.doTest("index.jsp");
                }
            });
            tasks.add(new Callable<Boolean>() {
                public Boolean call() throws Exception {
                    return webTest.doTest("index2.jsp");
                }
            });

            List<Future<Boolean>> futures = exService.invokeAll(tasks, 6, TimeUnit.SECONDS);
            boolean status = futures.get(0).get() && futures.get(1).get();

            stat.addStatus(TEST_NAME, ((status) ? stat.PASS : stat.FAIL));
        } catch (Exception ex) {
            ex.printStackTrace();
            stat.addStatus(TEST_NAME, stat.FAIL);
        }

        stat.printSummary();
    }

    public boolean doTest(String page) throws Exception {
        URL url = new URL("http://" + host  + ":" + port
                          + contextRoot + "/" + page);
     
        System.out.println("Connecting to: " + url.toString());

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.connect();
        int responseCode = conn.getResponseCode();

        System.out.println(page + ": " + responseCode);
        return (responseCode == 200);
    }
}
