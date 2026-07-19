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
public class SFSB2 implements Hello2 {

    @PostConstruct
    @TransactionAttribute(TransactionAttributeType.MANDATORY)
    public void init() {
        System.out.println("In SFSB2::init()");
    }
    
    public String test() throws EJBException {
	System.out.println("In SFSB2::test()");
        return "SFSB2";
    }

    @PreDestroy
    @TransactionAttribute(TransactionAttributeType.MANDATORY)
    public void destroy() {
        System.out.println("In SFSB2::destroy()");
    }
}
