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


package myapp;

import javax.persistence.*;
import javax.transaction.*;
import javax.annotation.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;


public class JpaServlet extends HttpServlet {

    @PersistenceUnit(unitName="pu1")
    private EntityManagerFactory emf;
    private EntityManager em;
    private @Resource UserTransaction utx;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        boolean status = false;

        out.println("@PersistenceUnit EntityManagerFactory=" + emf);
        out.println("@Resource UserTransaction=" + utx);

        em = emf.createEntityManager();
        out.println("createEM  EntityManager=" + em);

        String testcase = request.getParameter("testcase");
        System.out.println("testcase="+testcase);
        if (testcase != null) {
          JpaTest jt = new JpaTest(emf, em, utx, out);

	  try {

	    if ("llinit".equals(testcase)) {
                 status = jt.lazyLoadingInit();
	    } else if ("llfind".equals(testcase)) {
                 status = jt.lazyLoadingByFind(1);
	    } else if ("llquery".equals(testcase)) {
                 status = jt.lazyLoadingByQuery("Carla");
	    } 
            if (status) {
	      out.println(testcase+":pass");
	    } else {
	      out.println(testcase+":fail");
	    }
	  } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("servlet test failed");
            throw new ServletException(ex);
	  } 
	}
    }
}
