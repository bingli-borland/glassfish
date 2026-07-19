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


package com.astra.enterprise.tests.embedded.jsftest;

import javax.faces.bean.ManagedBean;

/**
 * @author bhavanishankar@java.net
 */

@ManagedBean(name = "testbean")
public class JSFTestBean {

    public TestTable[] getTestTable() {
        return testTable;
    }

    private TestTable[] testTable = new TestTable[]{
            new TestTable("BHAVANI", "+91999000000", "INDIA"),
            new TestTable("SHANKAR", "+199999999999", "USA"),
            new TestTable("Mr. X", "+122222222", "SFO"),
    };

    
    public class TestTable {
        String name;
        String number;
        String country;

        public TestTable(String name, String phone, String country) {
            this.name = name;
            this.number = phone;
            this.country = country;
        }

        public String getName() {
            return name;
        }

        public String getNumber() {
            return number;
        }

        public String getCountry() {
            return country;
        }
    }

}
