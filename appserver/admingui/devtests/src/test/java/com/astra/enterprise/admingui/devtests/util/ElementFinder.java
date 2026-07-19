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


package com.astra.enterprise.admingui.devtests.util;

import com.google.common.base.Function;
import com.thoughtworks.selenium.Wait;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedCondition;

/**
 *
 * @author jasonlee
 */
public class ElementFinder {
    private WebDriver driver;

    public ElementFinder(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement findElement(By locatorname, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        return wait.until(presenceOfElementLocated(locatorname));
    }

    public WebElement findElement(By locator, int timeout, ExpectedCondition<Boolean> condition) {
        WebDriverWait w = new WebDriverWait(driver, timeout);
        w.until(condition);

        return driver.findElement(locator);
    }

    private static Function<WebDriver, WebElement> presenceOfElementLocated(final By locator) {
        return new Function<WebDriver, WebElement>() {
            @Override
            public WebElement apply(WebDriver driver) {
                WebElement element = null;
                try {
                    element = driver.findElement(locator); 
                } catch (NoSuchElementException nse) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(ElementFinder.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    element = driver.findElement(locator); 
                }

                return element;
            }
        };
    }
}
