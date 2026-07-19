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

/**
 *
 * This will test The Config-006 Config validation using Bean validation feature
 * @author Bhakti Mehta
 */
public class ValidationTests extends AdminBaseDevTest {

    @Override
    protected String getTestDescription() {
        return "Tests config validation";
    }

    public static void main(String[] args) {
        ValidationTests tests = new ValidationTests();
        tests.runTests();
    }

    private void runTests() {
        startDomain();
        testClusterValidation();
        testNodeInstanceValidation();
        stopDomain();
        stat.printSummary();
    }

    private void testClusterValidation() {
        final String cname = "^%^%";
        final String goodcl = "validcl";
        final String junksysprops = "$$$$=bar";

        report("create-cluster-" + cname , !asadmin("create-cluster", cname));

        report("create-cluster-" + goodcl + "-junksysprop",!asadmin("create-cluser", "--systemproperties", junksysprops, goodcl));

    }

    private void testNodeInstanceValidation() {
        final String iname = "@#^%^%";
        final String goodins = "validins";
        final String junksysprops = "$$$$=bar";
        final String goodconfig="goodconfig";
        final String goodnode = "goodnode";

        report("create-instance-" + iname , !asadmin("create-instance", iname));

        report("create-local-instance-junksysprops", !asadmin("create-local-instance",
                        "--systemproperties", junksysprops, goodins));

        report("copy-config",!asadmin("copy-config",  "--systemproperties", "!@*^*^=bar", "default-config", goodconfig));

        report ("create-node-ssh", !asadmin ("create-node-ssh", "--nodehost", "*%*", "--installdir","/tmp/bar" ,goodnode ));


        report("create-sysprops",!asadmin( "create-system-properties", "A%S%S=bar"));

        report("issue11200-create-message-sec-provider", !asadmin( "create-message-security-provider", "--classname", "com.sun.foo", "--layer" ,"SOAP" ,"<script>alert(\"x\")</script>"));

        report("create-message-sec-provider-invalid-classname", ! asadmin( "create-message-security-provider", "--layer", "SOAP", 
                "--classname", "com/sun", "ggg"));
        
        report("create-audit-module-invalid-classname",! asadmin( "create-audit-module",
                "--classname", "*fffs344:33",  "foo1"));

    }
}
