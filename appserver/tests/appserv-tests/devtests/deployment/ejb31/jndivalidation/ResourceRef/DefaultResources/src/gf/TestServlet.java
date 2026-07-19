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


package gf;

import javax.annotation.Resource;
import javax.ejb.EJBContext;
import javax.ejb.SessionContext;
import javax.ejb.MessageDrivenContext;
import javax.ejb.TimerService;
import javax.enterprise.concurrent.ContextService;
import javax.enterprise.concurrent.ManagedExecutorService;
import javax.enterprise.concurrent.ManagedScheduledExecutorService;
import javax.enterprise.concurrent.ManagedThreadFactory;
import javax.enterprise.inject.spi.BeanManager;
import javax.jms.ConnectionFactory;
import javax.sql.DataSource;
import javax.transaction.UserTransaction;
import javax.transaction.TransactionSynchronizationRegistry;
import javax.validation.ValidatorFactory;
import javax.validation.Validator;

import org.omg.CORBA.ORB;

public class TestServlet {
    // Stored in Resource Reference Descriptor
    // java:comp/DefaultDataSource
    @Resource DataSource ds;

    // java:comp/DefaultJMSConnectionFactory
    @Resource ConnectionFactory cf;

    // java:comp/ORB
    @Resource ORB orb;


    // Stored in Resource Env Ref Descriptor
    // java:comp/DefaultManagedExecutorService
    @Resource ManagedExecutorService managedExecutorService;

    // java:comp/DefaultManagedScheduledExecutorService
    @Resource ManagedScheduledExecutorService managedScheduledExecutorService;

    // java:comp/DefaultManagedThreadFactory
    @Resource ManagedThreadFactory managedThreadFactory;

    // java:comp/DefaultContextService
    @Resource ContextService contextService;

    // java:comp/UserTransaction
    @Resource UserTransaction userTransaction;

    // java:comp/TransactionSynchronizationRegistry
    @Resource TransactionSynchronizationRegistry transactionSynchronizationRegistry;

    // java:comp/BeanManager
    @Resource BeanManager manager;

    // java:comp/ValidatorFactory
    @Resource ValidatorFactory validatorFactory;

    // java:comp/Validator
    @Resource Validator validator;

    @Resource SessionContext sessionContext;

    @Resource MessageDrivenContext messageDrivenContext;

    @Resource EJBContext ejbContext;

    @Resource TimerService timerService;


    // Stored in Env Props
    @Resource(lookup="java:module/ModuleName") String moduleName;

    @Resource(lookup="java:app/AppName") String appName;

    @Resource(lookup="java:comp/InAppClientContainer") boolean inAppClient;
}
