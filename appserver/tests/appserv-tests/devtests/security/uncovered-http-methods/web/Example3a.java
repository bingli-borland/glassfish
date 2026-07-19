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

import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = {"/Example3a"})
@ServletSecurity(httpMethodConstraints = {
                   @HttpMethodConstraint(value = "GET"),
                   @HttpMethodConstraint(value = "POST")
                 })
public class Example3a extends BaseServlet {
}
