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

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.ejb.SessionContext;
import javax.ejb.Stateful;
import javax.interceptor.Interceptors;

@Stateful
@SomeBindingType
@Interceptors(InterceptorB.class)
public class StatefulBean {

    @Resource
    private SessionContext sessionCtx;

    @EJB
	private SingletonBean singleton;

    @PostConstruct
	public void init() {
	System.out.println("In StatefulBean::init()");
	System.out.println("sessionCtx = " + sessionCtx);
	if( sessionCtx == null ) {
	    throw new EJBException("EE injection error");
	}
	singleton.hello();
    }

    public void hello() {
	System.out.println("In StatefulBean::hello()");
    }

    @PreDestroy
	public void destroy() {
	System.out.println("In StatefulBean::destroy()");
    }

    

}
