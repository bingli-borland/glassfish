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


package com.astra.enterprise.persistence.ejb.entitybean.container;

import java.util.logging.*;
import com.sun.logging.*;

/**
 * @author Mahesh Kannan
 */

public final class ReadOnlyBeanLocalNotifierImpl 
	implements com.sun.appserv.ejb.ReadOnlyBeanLocalNotifier
{

    private ReadOnlyBeanContainer robContainer;

    public ReadOnlyBeanLocalNotifierImpl(ReadOnlyBeanContainer container) {
		this.robContainer = container;
	}

    public void refresh (Object primaryKey)  {
		robContainer.setRefreshFlag(primaryKey);
    }

    public void refreshAll() {
        robContainer.refreshAll();
    }
}

