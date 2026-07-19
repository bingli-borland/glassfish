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


package admin;

import admin.AdminBaseDevTest;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author wnevins
 */
public class Reminders extends AdminBaseDevTest {
    public Reminders() {
    }

    public static void main(String[] args) {
        System.out.println("###################################################");
        System.out.println("###################################################");
        System.out.println("###################################################");
        System.out.println("##############   REMINDERS   ######################");
        System.out.println("HUGE Speedup ==>  use 'asadmin multimode -f cmds.txt' for the set/get commands");
        System.out.println("WHy does delete-domain print 'null' for non-existent domain?");
        System.out.println("###################################################");
        System.out.println("###################################################");
        System.out.println("###################################################");
        System.out.println("###################################################");

        new Reminders().report("Reminded Developer...", true);
    }

    @Override
    public String getTestName() {
        return "Reminders for Test Developers";
    }

    @Override
    protected String getTestDescription() {
        return "Reminders for Test Developers";
    }

    @Override
    public void subrun() {
        stat.printSummary();
    }
}
