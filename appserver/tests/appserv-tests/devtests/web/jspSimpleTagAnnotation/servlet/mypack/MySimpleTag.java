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


package mypack;

import java.io.IOException;
import java.io.StringWriter;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.SimpleTagSupport;
import javax.servlet.jsp.PageContext;
import javax.servlet.jsp.tagext.JspFragment;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;


public class MySimpleTag extends SimpleTagSupport {
	
  private boolean pConstructed = false;
  private PageContext pageContext;

  public void doTag() {

    this.pageContext = (PageContext) getJspContext();
    if (pConstructed) {
        pageContext.setAttribute("InjectMessage", "==PostConstruct==");
    }
    JspWriter out = pageContext.getOut();
    StringWriter sw = new StringWriter();
    try {
      JspFragment body = getJspBody();
      body.invoke(sw);
      out.println(sw.toString());
    } catch (IOException | JspException e) {
      e.printStackTrace();
    }
  }

  @PostConstruct
  public void myPostConstruct () {
     pConstructed = true;
  }

  @PreDestroy
  public void myPreDestroy () {
      pageContext.setAttribute("InjectMessage", "==PreDestroy==");
  }
}

