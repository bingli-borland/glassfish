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


package com.astra.enterprise.admingui.devtests;

import static org.junit.Assert.*;

import org.junit.Test;
import org.openqa.selenium.By;

/**
 * 
 * @author Jeremy Lv
 *
 */
public class LogViewerTest extends BaseSeleniumTestClass {

    // basic sanity test for log viewer
    @Test
    public void testLogViewer() {
        gotoDasPage();
        clickAndWait("treeForm:tree:applicationServer:applicationServer_link");
        String winHandleBefore = driver.getWindowHandle();
        clickByIdAction("propertyForm:propertyContentPage:logViewer");
        for(String winHandle : driver.getWindowHandles()){
            driver.switchTo().window(winHandle);
        }
        
        assertTrue(driver.findElement(By.className("TtlTxt_sun4")).getText().equals("Log Viewer"));
        driver.close();
        
        driver.switchTo().window(winHandleBefore);
    }

    // basic sanity test for raw log viewer
    @Test
    public void testRawLogViewer() {
        gotoDasPage();
        clickAndWait("treeForm:tree:applicationServer:applicationServer_link");
        String winHandleBefore = driver.getWindowHandle();
        clickByIdAction("propertyForm:propertyContentPage:logViewerRaw");
        for(String winHandle : driver.getWindowHandles()){
            driver.switchTo().window(winHandle);
        }
        
        assertTrue(driver.findElement(By.className("TtlTxt_sun4")).getText().equals("Raw Log Viewer"));
        driver.close();
        
        driver.switchTo().window(winHandleBefore);

    }
}

