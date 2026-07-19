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


package com.astra.enterprise.test.jms.defaultcf.client;

import javax.naming.*;
import javax.jms.*;
import com.astra.enterprise.test.jms.defaultcf.ejb.*;
import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;

public class Client {
    private final static SimpleReporterAdapter STAT = new SimpleReporterAdapter("appserv-tests");

    public static void main (String[] args) {
        STAT.addDescription("jms-default-connection-factory-ejb");
        Client client = new Client(args);
        client.doTest();
        STAT.printSummary("jms-default-connection-factory-ejbID");
    }

    public Client (String[] args) {
    }

    public void doTest() {
        String ejbName = "SessionBeanDefault";
        String text = "Hello World Default!";
        try {
            Context ctx = new InitialContext();
            SessionBeanDefaultRemote beanRemote = (SessionBeanDefaultRemote) ctx.lookup(SessionBeanDefaultRemote.RemoteJNDIName);
            beanRemote.sendMessage(text);
            boolean received = beanRemote.checkMessage(text);
            if (received)
                STAT.addStatus("jms-default-connection-factory-ejb " + ejbName, STAT.PASS);
            else
                STAT.addStatus("jms-default-connection-factory-ejb " + ejbName, STAT.FAIL);
        } catch(Exception e) {
            e.printStackTrace();
            STAT.addStatus("jms-default-connection-factory-ejb " + ejbName, STAT.FAIL);
        }
    }
}
