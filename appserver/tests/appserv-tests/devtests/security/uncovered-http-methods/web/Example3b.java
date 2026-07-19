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


package com.astra.enterprise.jacc.test.uncoveredmethods;

import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.EmptyRoleSemantic;
import javax.servlet.annotation.WebServlet;


@WebServlet(urlPatterns = {"/Example3b/*"})
@ServletSecurity(value = @HttpConstraint(EmptyRoleSemantic.PERMIT),
                 httpMethodConstraints = {
                   @HttpMethodConstraint(value = "GET", rolesAllowed = "users"),
                   @HttpMethodConstraint(value = "POST", rolesAllowed = "users")
                 })
public class Example3b extends BaseServlet {
}
