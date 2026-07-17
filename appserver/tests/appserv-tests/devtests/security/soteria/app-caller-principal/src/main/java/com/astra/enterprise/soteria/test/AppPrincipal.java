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


package com.astra.enterprise.soteria.test;

import java.security.Principal;

/**
 * Created by vinay on 7/8/17.
 */
public class AppPrincipal implements Principal {
    String name;

    public AppPrincipal(String name){
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
