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


package com.astra.enterprise.admin.cli;

import com.sun.enterprise.admin.cli.AdminMain;
import com.sun.enterprise.admin.cli.Environment;
import com.sun.enterprise.admin.remote.Metrix;

/**
 * The asadmin main program.
 */
public class AsadminMain extends AdminMain {


    public static void main(String[] args) {
//        Metrix.event("START");
        Environment.setPrefix("AS_ADMIN_");
        Environment.setShortPrefix("AS_");
        int code = new AsadminMain().doMain(args);
//        Metrix.event("DONE");
//        System.out.println("METRIX:");
//        System.out.println(Metrix.getInstance().toString());
        System.exit(code);
    }

    protected String getCommandName() {
        return "asadmin";
    }
}
