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


package com.astra.enterprise.jersey.examples.jersey_cdi.resources;

import java.math.BigDecimal;
import javax.enterprise.context.RequestScoped;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

/**
 *
 * @author Paul.Sandoz@Oracle.Com
 */
@RequestScoped
public class FormBean {

    @FormParam("x") BigDecimal x;

    @DefaultValue("1") @FormParam("y") BigDecimal y;

    // Getter methods are required because this bean will be proxied
    // (@RequestScoped) so any reference accessing the fields directly will
    // not obtain the correct values

    public BigDecimal getX() {
        return x;
    }

    public BigDecimal getY() {
        return y;
    }
}
