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

import java.io.IOException;

import javax.inject.Inject;
import javax.security.enterprise.SecurityContext;
import javax.security.enterprise.CallerPrincipal;
import javax.servlet.ServletException;
import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.security.Principal;
import java.util.Optional;
import java.util.Set;

/**
 * The Servlet which validates if for the authenticated user, both
 * container and caller principals are present in the subject
 * representing the caller.
 */
@WebServlet("/valildateAvailablePrincipalServlet")
@ServletSecurity(@HttpConstraint(rolesAllowed = "foo"))
public class ValidateAvailablePrincipalServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    
    @Inject
    private SecurityContext securityContext;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        boolean isUserInRole = securityContext.isCallerInRole("foo");
        boolean hasContainerCallerPrincipal = false;
        boolean hasApplicationCallerPrincipal = false;

        Principal containerCallerPrincipal = securityContext.getCallerPrincipal();

        if (containerCallerPrincipal instanceof javax.security.enterprise.CallerPrincipal) {
            hasContainerCallerPrincipal = true;
        }

        Set<Principal> principals = securityContext.getPrincipalsByType(java.security.Principal.class);

        Optional<Principal> principalOptional = principals.stream().filter((p) -> p.getClass().getName() == CallerPrincipal.class
                .getName())
                .findAny();
        if (principalOptional.isPresent()) {
            Principal applicationPrincipal = principalOptional.get();
            if(applicationPrincipal.equals(containerCallerPrincipal)) {
                response.getWriter().write("containerPrincipal:" + containerCallerPrincipal + "\n");
                response.getWriter().write("appPrincipal:" + applicationPrincipal + "\n");
                hasApplicationCallerPrincipal = true;
                response.getWriter().write("hasApplicationCallerPrincipal:" + hasApplicationCallerPrincipal + "\n");
            }
        }
        if (!hasApplicationCallerPrincipal && hasContainerCallerPrincipal && isUserInRole) {
            response.getWriter().write(String.format("Container caller principal and application caller principal must have " +
                            "been one and the same but are not for user %s in role " +
                            "%s",
                    containerCallerPrincipal.getName(), "foo"));
        } else {
            response.getWriter().write(String.format("Both container caller principal and application caller principals are one" +
                            " and the same for user %s in role %s",
                    containerCallerPrincipal.getName(), "foo"));
        }
    }
}
