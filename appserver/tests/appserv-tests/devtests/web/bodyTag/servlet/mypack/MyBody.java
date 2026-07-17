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


package mypack;

import javax.servlet.jsp.tagext.BodyTagSupport;
import javax.servlet.jsp.PageContext;


public class MyBody extends BodyTagSupport {
	
  public int doEndTag() {

    try {
        if (bodyContent != null)
            pageContext.getOut().print(bodyContent.getString());
    } catch (java.io.IOException ioe) {
    }
    return EVAL_PAGE;
  }

  public int doStartTag() {
      return EVAL_BODY_BUFFERED;
  }
}

