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

import javax.annotation.security.DeclareRoles;
import javax.inject.Inject;
import javax.security.enterprise.SecurityContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.glassfish.soteria.SecurityContextImpl;
import java.util.stream.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
/**
 * Test Servlet that prints out the name of the authenticated caller and whether
 * this caller is in any of the roles {foo, bar, kaz}
 * 
 *
 */
@DeclareRoles({ "foo", "bar", "kaz" })
@WebServlet("/servlet")
public class Servlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    
    @Inject
    private SecurityContext securityContext;

    private void tagHttpRequest(HttpServletRequest request,String methodName){

        if(request.getAttribute("methodInvList") == null){
            List<String> invList= new ArrayList<>();
            invList.add(methodName);
            request.setAttribute("methodInvList", invList.stream().collect(Collectors.joining(",")));
        }else{
            String invListStr = (String)request.getAttribute("methodInvList");
            List<String> invList = new ArrayList(Arrays.asList(invListStr.split(",")));
            invList.add(methodName);
            request.setAttribute("methodInvList", invList.stream().collect(Collectors.joining(",")));
        }
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


        tagHttpRequest(request,"doGet");
        response.getWriter().write("This is a servlet \n");

        String webName = null;
        if (request.getUserPrincipal() != null) {
            webName = request.getUserPrincipal().getName();
        }

        response.getWriter().write("web username: " + webName + "\n");

        response.getWriter().write("web user has role \"foo\": " + request.isUserInRole("foo") + "\n");
        response.getWriter().write("web user has role \"bar\": " + request.isUserInRole("bar") + "\n");
        response.getWriter().write("web user has role \"kaz\": " + request.isUserInRole("kaz") + "\n");
        
        String contextName = null;
        if (securityContext.getCallerPrincipal() != null) {
            contextName = securityContext.getCallerPrincipal().getName();
        }
        
        response.getWriter().write("context username: " + contextName + "\n");

        
        response.getWriter().write("context user has role \"foo\": " + securityContext.isCallerInRole("foo") + "\n");
        response.getWriter().write("context user has role \"bar\": " + securityContext.isCallerInRole("bar") + "\n");
        response.getWriter().write("context user has role \"kaz\": " + securityContext.isCallerInRole("kaz") + "\n");
        
        response.getWriter().write("has access " + securityContext.hasAccessToWebResource("/protectedServlet") + "\n");
        
        response.getWriter().write("All declared roles of user " + ((SecurityContextImpl)securityContext).getAllDeclaredCallerRoles() + "\n");
        String invListStr = (String)request.getAttribute("methodInvList");
        response.getWriter().write("OrderingList: " + invListStr);
        boolean doLogout = Boolean.parseBoolean(request.getParameter("doLogout"));
        if(doLogout)
            request.logout();
    }

}
