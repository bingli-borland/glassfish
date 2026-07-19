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


package com.astra.enterprise.cdi.transaction;

import org.junit.Test;

import javax.enterprise.context.spi.Contextual;
import javax.enterprise.context.spi.CreationalContext;

import static junit.framework.Assert.assertSame;
import static org.easymock.EasyMock.*;
import org.easymock.EasyMockSupport;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class TransactionScopedBeanTest {

    @Test
    public void testAllMethods() {
        LocalBean localBean = new LocalBean();
        EasyMockSupport mockSupport = new EasyMockSupport();
        Contextual<LocalBean> contextual = (Contextual<LocalBean>) mockSupport.createMock(Contextual.class);
        CreationalContext<LocalBean> creationalContext = (CreationalContext<LocalBean>) mockSupport.createMock(CreationalContext.class);
        TransactionScopedContextImpl transactionScopedContext = mockSupport.createMock(TransactionScopedContextImpl.class);

        // test getContextualInstance
        TransactionScopedBean<LocalBean> transactionScopedBean = getTransactionScopedBean(mockSupport,
                                                                                          localBean,
                                                                                          contextual,
                                                                                          creationalContext,
                                                                                          transactionScopedContext);
        assertSame(localBean, transactionScopedBean.getContextualInstance());
        // test afterCompletion
        contextual.destroy( localBean, creationalContext );
        mockSupport.replayAll();

        transactionScopedBean.afterCompletion( 0 );

        mockSupport.verifyAll();
        mockSupport.resetAll();
    }

    private class LocalBean {

    }

    public static <T> TransactionScopedBean<T> getTransactionScopedBean(EasyMockSupport mockSupport,
                                                                        T localBean,
                                                                        Contextual<T> contextual,
                                                                        CreationalContext<T> creationalContext,
                                                                        TransactionScopedContextImpl transactionScopedContext) {
        expect( contextual.create( creationalContext ) ).andReturn( localBean );
        mockSupport.replayAll();

        TransactionScopedBean<T> transactionScopedBean = new TransactionScopedBean<T>(contextual, creationalContext,transactionScopedContext);
        assertSame(localBean, transactionScopedBean.getContextualInstance());

        mockSupport.verifyAll();
        mockSupport.resetAll();
        return transactionScopedBean;
    }
}
