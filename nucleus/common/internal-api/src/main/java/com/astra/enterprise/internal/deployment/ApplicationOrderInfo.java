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


package com.astra.enterprise.internal.deployment;

import com.sun.enterprise.config.serverbeans.Application;

/**
 * This class holds the Application and the order that it occurs
 * in domain.xml.  When the server starts, applications are loaded
 * according to the deployment-order attribute, but for applications
 * that have the same deployment-order, the application that occurs
 * first in domain.xml is loaded first.
 */
public class ApplicationOrderInfo {
  private Application application;
  private int originalOrder;

  public ApplicationOrderInfo(Application app,
                              int order) {
    application = app;
    originalOrder = order;
  }

  public Application getApplication() {
    return application;
  }

  public int getOriginalOrder() {
    return originalOrder;
  }
}


