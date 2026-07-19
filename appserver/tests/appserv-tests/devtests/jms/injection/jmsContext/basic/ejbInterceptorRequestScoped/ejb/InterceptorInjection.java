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


package com.astra.enterprise.test.jms.injection.ejb;

import javax.annotation.Resource;
import javax.inject.Inject;
import javax.interceptor.*;
import javax.ejb.*;
import javax.jms.*;

/**
 *
 * @author LILIZHAO
 */
@Stateless(mappedName="InterceptorInjection/remote")
public class InterceptorInjection implements InterceptorInjectionRemote {
    private static String requestScope = "around RequestScoped";
	
    @Resource(mappedName = "jms/jms_unit_test_Queue")
    private Queue queue;

    @Inject
    @JMSConnectionFactory("jms/jms_unit_test_QCF")
    @JMSSessionMode(JMSContext.AUTO_ACKNOWLEDGE)
    private JMSContext jmsContext;

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @Override
    @Interceptors(MyInterceptor.class) 
    public void sendMessage(String text) {
    }

    @Override
    public boolean checkMessageAndScoped(String text) {

       System.out.println("JMSContext:"+ MyInterceptor.context);
       if (MyInterceptor.context.indexOf(requestScope) != -1){
            System.out.println("The context variables used in the call are in requestScope scope.");
        }else{
            System.out.println("TThe context variables used in the call are NOT in requestScope scope.");
            return false;
        }

        try {
            JMSConsumer consumer = jmsContext.createConsumer(queue);
            Message msg = consumer.receive(30000L);
            if (msg instanceof TextMessage) {
                String content = ((TextMessage) msg).getText();
                if (text.equals(content))
                    return true;
            }
            return false;
        } catch (Exception e) {
            throw new EJBException(e);
        }
    }
}
