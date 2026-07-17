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


package org.glassfish.jacc.test.uncoveredmethods;

import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;


@WebServlet(urlPatterns = {"/Covered3a"})
@ServletSecurity()
public class Covered3a extends BaseServlet {
}
