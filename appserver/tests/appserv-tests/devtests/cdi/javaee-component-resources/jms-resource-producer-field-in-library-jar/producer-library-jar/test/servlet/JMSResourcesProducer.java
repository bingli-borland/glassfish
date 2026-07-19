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


package test.servlet;

import javax.annotation.Resource;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.Queue;
import javax.jms.Session;


@ApplicationScoped
public class JMSResourcesProducer {

    @Resource(mappedName = "jms/ConnectionFactory")
    private ConnectionFactory connectionFactory;

    @SuppressWarnings("unused")
    @Produces
    @Resource(mappedName = "jms/Queue")
    private Queue queue;

    @Produces
    public Session produceSession() throws JMSException {
        /*try {
            connectionFactory = (ConnectionFactory) new javax.naming.InitialContext().lookup("jms/ConnectionFactory");
        } catch (javax.naming.NamingException exc) {
            throw new RuntimeException("couldn't lookup JMS Session", exc);
        }*/
        // as per EJB 3.1 specs $13.3.5
        return connectionFactory.createConnection().createSession(true, 0);
    }
}
