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


package eetimer;

import java.util.Map;
import java.util.logging.Level;

public class MigrateTimersTest extends TimerTestBase {

    public static void main(String[] args) {
        (new MigrateTimersTest()).runTests();
    }

    @Override
    protected String getTestDescription() {
        return "devtests for migrate-timers";
    }

    public void runTests() {
        try {
            deployEjbCreateTimers(cluster_name);
            migrateTimers();
            migrateTimersWithTarget();
            migrateTimersOutsideCluster();
        } finally {
            //all associated timers will be removed upon undeploy, even if some
            //instances are offline. 
            undeployEjb(cluster_name);
        }
        stat.printSummary();
    }

    //--target not specified, default to "server", should pick a running instance
    //from the same cluster
    public void migrateTimers() {
        String testName = "migrateTimers";
        
        //no automatic migration when stopping a instance since gms has been disabled
        asadmin("stop-instance", instance_name_1);
        AsadminReturn output = asadminWithOutput("migrate-timers", instance_name_1);
        logger.log(Level.INFO, "Finished migrate-timer: {0}", new Object[]{output.outAndErr});

        output = asadminWithOutput("list-timers", cluster_name);
        Map<String, Integer> timerCounts = countInstanceTimers(output.out);
        report(testName + instance_name_1 + "-0", timerCounts.get(instance_name_1) == 0);
        report(testName + instance_name_2 + "-2", timerCounts.get(instance_name_2) == 2);
    }

    public void migrateTimersWithTarget() {
        String testName = "migrateTimersWithTarget";

        //no automatic migration when stopping a instance since gms has been disabled
        asadmin("stop-instance", instance_name_2);
        asadmin("start-instance", instance_name_1);
        AsadminReturn output = asadminWithOutput("migrate-timers", "--target", instance_name_1 ,instance_name_2);
        logger.log(Level.INFO, "Finished migrate-timer: {0}", new Object[]{output.outAndErr});

        output = asadminWithOutput("list-timers", cluster_name);
        Map<String, Integer> timerCounts = countInstanceTimers(output.out);

        //3 timers in instance_1: 2 migrated from instance_2, 1 created after restart
        report(testName + instance_name_1 + "-3", timerCounts.get(instance_name_1) == 3);
        report(testName + instance_name_2 + "-0", timerCounts.get(instance_name_2) == 0);
    }

    public void migrateTimersOutsideCluster() {
        String testName = "migrateTimersOutsideCluster";
        
        //no automatic migration when stopping a instance since gms has been disabled
        asadmin("stop-instance", instance_name_1);
        asadmin("start-instance", instance_name_3);
        AsadminReturn output = asadminWithOutput("migrate-timers", "--target", instance_name_3, instance_name_1);
        logger.log(Level.INFO, "Finished migrate-timer: {0}", new Object[]{output.outAndErr});
        report(testName, output.returnValue == false);
    }
}
