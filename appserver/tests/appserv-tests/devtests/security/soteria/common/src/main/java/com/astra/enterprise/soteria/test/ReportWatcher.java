/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.soteria.test;

import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import com.sun.ejte.ccl.reporter.SimpleReporterAdapter;
public class ReportWatcher extends TestWatcher{

    private SimpleReporterAdapter stat;
    private String testId;

    public ReportWatcher(SimpleReporterAdapter stat, String testId) {
        this.stat=stat;
        this.testId=testId;
    }

    @Override
      protected void starting(Description description){
        stat.addDescription(testId + " " + description.getMethodName());
      }

      @Override
      protected void failed(Throwable e, Description description) {
          stat.addStatus(testId + " " + description.getMethodName() , stat.FAIL);
      }

      @Override
      protected void succeeded(Description description) {
          stat.addStatus(testId + " " + description.getMethodName() , stat.PASS);
      }

      protected void printSummary(){
        stat.printSummary();
      }
}
