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

import org.easymock.EasyMockSupport;
import org.junit.Test;

import javax.enterprise.inject.spi.*;

import static org.easymock.EasyMock.anyObject;
import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.isA;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class TransactionScopedContextExtensionTest {
    @Test
    public void testafterBeanDiscovery() {
        EasyMockSupport mockSupport = new EasyMockSupport();
        AfterBeanDiscovery event = mockSupport.createMock(AfterBeanDiscovery.class);
        BeanManager beanManager = mockSupport.createMock(BeanManager.class);
        AnnotatedType<TransactionScopedCDIEventHelperImpl> annotatedType = (AnnotatedType<TransactionScopedCDIEventHelperImpl>) mockSupport.createMock(AnnotatedType.class);
        InjectionTargetFactory injectionTargetFactory = mockSupport.createMock(InjectionTargetFactory.class);
        InjectionTarget injectionTarget = mockSupport.createMock(InjectionTarget.class);

        event.addContext(isA(TransactionScopedContextImpl.class));
        expect(beanManager.createAnnotatedType(TransactionScopedCDIEventHelperImpl.class)).andReturn(annotatedType);
        expect(beanManager.getInjectionTargetFactory(annotatedType)).andReturn(injectionTargetFactory);
        expect(injectionTargetFactory.createInjectionTarget(anyObject(Bean.class))).andReturn(injectionTarget);
        event.addBean(anyObject(Bean.class));
        mockSupport.replayAll();

        TransactionScopedContextExtension transactionScopedContextExtension = new TransactionScopedContextExtension();
        transactionScopedContextExtension.afterBeanDiscovery( event, beanManager );

        mockSupport.verifyAll();
        mockSupport.resetAll();
    }
}
