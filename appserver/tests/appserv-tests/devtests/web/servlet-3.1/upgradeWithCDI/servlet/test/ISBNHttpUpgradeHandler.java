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


package test;

import javax.inject.Inject;
import javax.naming.InitialContext;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpUpgradeHandler;
import javax.servlet.http.WebConnection;

/**
 * The protocol is as follows:
 * Client:
 *  (a_isbn_to_be_verified CRLF)*| EXIT
 *   and tokens can be separated by " \t\n\r\f".
 * Server:
 *  (a_previous_isbn (true|false) CRLF)*
 */
public class ISBNHttpUpgradeHandler implements HttpUpgradeHandler {
    @Inject
    private ISBNValidator isbnValidator;

    private boolean debug = false;

    private String appName = null;

    public ISBNHttpUpgradeHandler() {
    }

    @Override
    public void init(WebConnection wc) {
        System.out.println("ISBNHttpUpgradeHandler.init");
        try {
            InitialContext initialContext = new InitialContext();
            appName = (String)initialContext.lookup("java:app/AppName");
            if (debug) {
                System.out.println("--> appName: " + appName);
            }

            ServletInputStream input = wc.getInputStream();
            ReadListenerImpl readListener =
                new ReadListenerImpl(appName, input, wc, isbnValidator, debug);
            input.setReadListener(readListener);
            wc.getOutputStream().flush();
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void destroy() {
        if (debug) {
            System.out.println("--> destroy");
        }
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }
}
