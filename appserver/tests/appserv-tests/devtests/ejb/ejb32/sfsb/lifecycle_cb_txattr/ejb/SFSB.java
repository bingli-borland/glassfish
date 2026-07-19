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


package com.acme;

import javax.ejb.*;
import javax.persistence.*;
import javax.annotation.*;

import javax.naming.InitialContext;

import javax.management.j2ee.ManagementHome;

@Stateful
@LocalBean
public class SFSB implements Hello {

    @PostConstruct
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void init() {
        System.out.println("In SFSB::init()");
(new Exception("init")).printStackTrace();
    }
    
    public String test() throws EJBException {
	System.out.println("In SFSB::test()");
        return "SFSB";
    }

    @PreDestroy
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void destroy() {
        System.out.println("In SFSB::destroy()");
(new Exception("destroy")).printStackTrace();
    }
}
