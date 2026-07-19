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


package com.astra.enterprise.devtests.web.gendocschema;

import java.io.File;

import com.sun.appserv.test.BaseDevTest;

public class GenerateDocumentSchema extends BaseDevTest {
    public static void main(String[] args) {
        new GenerateDocumentSchema().run();
    }

    @Override
    protected String getTestName() {
        return "gen-doc-schema";
    }

    @Override
    protected String getTestDescription() {
        return "gen-doc-schema";
    }

    public void run() {
        try {
            report("generate-schema-doc", asadmin("generate-domain-schema"));
            report("verify-report-file",
                new File(System.getenv("S1AS_HOME"), "domains/domain1/config/index.html").exists());
        } finally {
            stat.printSummary();
        }
    }
}
