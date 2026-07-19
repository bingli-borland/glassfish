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
import javax.naming.*;
import javax.jms.*;
import com.sun.ejte.ccl.reporter.*;
import test.*;
import com.astra.enterprise.test.jms.injection.ejb.*;

/*
 * Unit test for resource injection into servlet filter.
 */
public class WsTest {

    private static final String TEST_NAME = "jms-injection-ws(TransactionScoped)";
    private static final String EXPECTED_RESPONSE = "JSP Hello World!";

    private static SimpleReporterAdapter stat = new SimpleReporterAdapter("appserv-tests");

    private String host;
    private String port;
    private String contextRoot;
    private static String transactionScope = "around TransactionScoped";

    public WsTest(String[] args) {
        host = args[0];
        port = args[1];
        contextRoot = args[2];
    }
    
    public static void main(String[] args) {

        stat.addDescription("Unit test for resource injection into webservice "
                            + "filter"+"(TransactionScoped)");
        WsTest wsTest = new WsTest(args);
        try {
            wsTest.doTest();
            stat.addStatus(TEST_NAME, stat.PASS);
        } catch (Exception ex) {
            stat.addStatus(TEST_NAME, stat.FAIL);
            ex.printStackTrace();
        }
        stat.printSummary();
    }

    public void doTest() throws Exception {
        String text = "WebService Hello World!";
        NewWebService_Service service = new NewWebService_Service_Impl();
        NewWebService_PortType stub = service.getNewWebServicePort();
        if(stub.hello(text).indexOf(transactionScope) == -1)
            throw new Exception("NOT in transactionScope scope!");

        Context ctx = new InitialContext();
        MessageReceiverRemote beanRemote = (MessageReceiverRemote) ctx.lookup(MessageReceiverRemote.RemoteJNDIName);
        boolean received = beanRemote.checkMessage(text);
        if (!received)
            throw new Exception("JMS Message Not Received!");
    }
}
