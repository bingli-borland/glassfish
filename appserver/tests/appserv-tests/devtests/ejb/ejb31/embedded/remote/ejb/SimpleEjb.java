/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.tests.ejb.remote;

import javax.ejb.Stateless;
import javax.ejb.Remote;

/**
 * @author Marina Vatkina
 */
@Stateless
@Remote(SimpleRemote.class)
public class SimpleEjb {

    public String saySomething() {
        return "hello";
    }
}
