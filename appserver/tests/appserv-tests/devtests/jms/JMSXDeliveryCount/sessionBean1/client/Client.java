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


package com.astra.enterprise.test.jms.jmsxdeliverycount.client;

import javax.naming.*;
import javax.jms.*;
import com.astra.enterprise.test.jms.jmsxdeliverycount.ejb.*;
import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

public class Client {
    private final static SimpleReporterAdapter STAT = new SimpleReporterAdapter("appserv-tests");

    public static void main (String[] args) {
        STAT.addDescription("JMSXDeliveryCount-stateless-ejb1");
        Client client = new Client(args);
        client.doTest();
        STAT.printSummary("JMSXDeliveryCount-stateless-ejb1ID");
    }

    public Client (String[] args) {
    }

    public void doTest() {
        String ejbName = "MySessionBean";
        String text = "Hello World!";
        try {
            Context ctx = new InitialContext();
            MySessionBeanRemote beanRemote = (MySessionBeanRemote) ctx.lookup(MySessionBeanRemote.RemoteJNDIName);
            beanRemote.sendMessage(text);

            boolean received1 = beanRemote.checkMessage1(text);
            boolean received2 = beanRemote.checkMessage2(text);
            if (received1 && received2)
                STAT.addStatus("JMSXDeliveryCount-ejb1 " + ejbName, STAT.PASS);
            else
                STAT.addStatus("JMSXDeliveryCount-ejb1 " + ejbName, STAT.FAIL);
        } catch(Exception e) {
            e.printStackTrace();
            STAT.addStatus("JMSXDeliveryCount-ejb1 " + ejbName, STAT.FAIL);
        }
    }
}
