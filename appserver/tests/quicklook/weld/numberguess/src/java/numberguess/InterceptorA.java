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


package numberguess;

import javax.interceptor.*;
import javax.annotation.*;
import javax.ejb.EJB;
import javax.inject.Inject;
import java.io.Serializable;

@Interceptor
@SomeBindingType
public class InterceptorA implements Serializable {

    @EJB
    private StatelessLocal statelessLocal;

    @Inject Foo foo;

    @AroundInvoke
    public Object around(InvocationContext ctx) throws Exception {

        System.out.println("In InterceptorA::around");
        return ctx.proceed();

    }

    @PostConstruct
    public void init(InvocationContext ctx) {
        System.out.println("In InterceptorA::init()");

        System.out.println("statelessLocal = " + statelessLocal);
        System.out.println("foo = " + foo);

        try {
            ctx.proceed();
        } catch (Exception ignore ) {}
    }

    @PreDestroy
    public void destroy(InvocationContext ctx) {
        System.out.println("In InterceptorA::destroy()");
        try {
            ctx.proceed();
        } catch (Exception ignore ) {}
    }

}
