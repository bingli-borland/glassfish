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


package com.astra.enterprise.jacc.test.uncoveredmethods;

import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.annotation.WebServlet;


@WebServlet(urlPatterns = {"/Covered3b"})
@ServletSecurity(value = @HttpConstraint(transportGuarantee=TransportGuarantee.CONFIDENTIAL))
public class Covered3b extends BaseServlet {
}
