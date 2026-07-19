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
import javax.ejb.EJBException;
import javax.ejb.SessionContext;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;


@Singleton
@Startup
@ApplicationScoped
public class SingletonBean {

    @Resource
    private SessionContext sessionCtx;

    @Inject
    private StatelessLocal statelessLocal;

    @PostConstruct
	public void init() {
    	System.out.println("In SingletonBean::init()");
    	System.out.println("sessionCtx = " + sessionCtx);
    	if( sessionCtx == null ) {
    	    throw new EJBException("EE injection error");
    	}
    }

    public void hello() {
    	System.out.println("In SingletonBean::hello()");
    	statelessLocal.hello();
    }

    @PreDestroy
	public void destroy() {
    	System.out.println("In SingletonBean::destroy()");
    }

    

}
