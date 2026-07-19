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


package com.sun.enterprise.transaction.xa;

//import com.sun.enterprise.transaction.monitor.JTSMonitorMBean;
//import com.sun.enterprise.admin.event.tx.TransactionsRecoveryEvent;
//import com.sun.enterprise.admin.event.tx.TransactionsRecoveryEventListener;
//import com.sun.enterprise.admin.event.AdminEventListenerException;

//import com.sun.enterprise.server.ApplicationServer;
import com.sun.enterprise.util.i18n.StringManager;

public class TransactionsRecoveryEventListenerImpl /** implements  TransactionsRecoveryEventListener **/ {
 
        // Sting Manager for Localization
    private static StringManager sm = StringManager.getManager(TransactionsRecoveryEventListenerImpl.class);


   /**
    * Recovers taransactions for given instance
    * @param event - TransactionsRecoveryEvent containing data to recovery
    *
   public void processEvent(TransactionsRecoveryEvent event) throws AdminEventListenerException
   {
       // System.out.println("====>TransactionsRecoveryEventListener.processEvent"+
       //     "request for recovery transactions on server="+
       //     event.getServerName() + " logDir=" + event.getLogDir());

        String currentServer = ApplicationServer.getServerContext().getInstanceName();

        boolean delegated = (!currentServer.equals(event.getServerName()));

        //call recover method.
        try {
            JTSMonitorMBean.recover(delegated, event.getLogDir());
        } catch (Exception ex) {
            if (ex.getMessage() != null)
                throw new AdminEventListenerException(ex.getMessage());
            else
                throw new AdminEventListenerException(sm.getString("transaction.unexpected_exception_in_recover-transactions"));
        }
   }
    **/
}
