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


package com.astra.enterprise.tests.jms.injection;

import javax.ejb.*;
import javax.inject.Inject;
import javax.jms.*;

/**
 * @author David Zhao
 */
@Stateless
public class SimpleEjb {

    @Inject
    @JMSConnectionFactory("java:comp/DefaultJMSConnectionFactory")
    @JMSSessionMode(JMSContext.AUTO_ACKNOWLEDGE)
    private JMSContext jmsContext;

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public boolean testRequestScope() {
        boolean result = false;
        try {
            if (jmsContext != null) {
                String jc = jmsContext.toString();
                if (jc != null) {
                    if (jc.indexOf("RequestScoped") > -1)
                        result = true;
                    else
                        System.out.println("ERROR: Unexpected injected JMSContext instance: " + jc);
                } else {
                    System.out.println("ERROR: JMSContext.toString() is null.");
                }
            } else {
                System.out.println("ERROR: Injected JMSContext is null.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public boolean testTransactionScope() {
        boolean result = false;
        try {
            if (jmsContext != null) {
                String jc = jmsContext.toString();
                if (jc != null) {
                    if (jc.indexOf("TransactionScoped") > -1)
                        result = true;
                    else
                        System.out.println("ERROR: Unexpected injected JMSContext instance: " + jc);
                } else {
                    System.out.println("ERROR: JMSContext.toString() is null.");
                }
            } else {
                System.out.println("ERROR: Injected JMSContext is null.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
