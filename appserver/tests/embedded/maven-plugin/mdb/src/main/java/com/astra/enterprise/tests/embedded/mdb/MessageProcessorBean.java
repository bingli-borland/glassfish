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


package com.astra.enterprise.tests.embedded.mdb;

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author bhavanishankar@dev.java.net
 */

@MessageDriven(mappedName = "jms/TestQueue", activationConfig = {
        @ActivationConfigProperty(propertyName = "acknowledgeMode", propertyValue = "Auto-acknowledge"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue")
})
public class MessageProcessorBean implements MessageListener {

    private static Logger logger = Logger.getAnonymousLogger();

    public void onMessage(Message message) {
        try {
            String msg = ((TextMessage) message).getText();
            logger.log(Level.INFO, "Message Received [" + msg + "]");
            FileOutputStream os = new FileOutputStream(new File(
                    System.getProperty("java.io.tmpdir"), "embedded_mdb_onmessage.txt"));
            os.write(msg.getBytes());
            os.flush();
            os.close();
        } catch (Exception ex) {
            logger.log(Level.WARNING, ex.getMessage(), ex);
        }
    }
}
