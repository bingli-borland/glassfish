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


package com.oracle.hk2devtest.isolation1;

import java.io.Serializable;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;

@Stateless
@LocalBean
@EJB(name="java:app/env/forappclient", beanInterface=Isolation1.class)
public class Isolation1Bean implements Isolation1, Serializable {

    public String helloWorld() {
      return "Hello, World!";
    }

}
