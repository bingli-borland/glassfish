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


package test.admincli;

import org.testng.annotations.Test;
import org.testng.Assert;
import test.admincli.util.*;

//@Test(sequential = true)
public class ExistStatusTests {
    private boolean execReturn = false;
    private String ASADMIN = System.getProperty("ASADMIN");
    private String cmd, cmd1;
    @Test
    public void createJDBCPool() throws Exception {
//        System.out.println(ASADMIN);
        cmd = ASADMIN + " create-jdbc-connection-pool " +
            "--datasourceclassname=org.apache.derby.jdbc.ClientDataSource --property " +
            "DatabaseName=sun-appserv-samples:PortNumber=1527:serverName=localhost:Password=APP:User=APP QLJdbcPool";

        execReturn = RtExec.execute(cmd);
        Assert.assertEquals(execReturn, true, "Create jdbc connection pool failed ...");
    }

    @Test(dependsOnMethods = { "createJDBCPool" })
    public void pingJDBCPool() throws Exception {
//      extra ping of DerbyPool to create sun-appserv-samples DB.
        cmd = ASADMIN + " ping-connection-pool DerbyPool";
        RtExec.execute(cmd);
        cmd1 = ASADMIN + " ping-connection-pool QLJdbcPool";
        execReturn = RtExec.execute(cmd1);
        Assert.assertEquals(execReturn, true, "Ping jdbc connection pool failed ...");
    }

    @Test(dependsOnMethods = { "pingJDBCPool" })
    public void deleteJDBCPool() throws Exception {
        cmd = ASADMIN + " delete-jdbc-connection-pool QLJdbcPool";
        execReturn = RtExec.execute(cmd);
        Assert.assertEquals(execReturn, true, "Delete jdbc connection pool failed ...");
    }
}
