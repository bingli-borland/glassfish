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


package com.sun.enterprise.admin.servermgmt.domain;

import java.util.Properties;

import org.testng.annotations.Test;

import com.sun.enterprise.admin.servermgmt.DomainConfig;
import com.sun.enterprise.admin.servermgmt.DomainException;

public class TestDomainPortValidator {

    private DomainPortValidator _portValidator = null;

    @Test (expectedExceptions = DomainException.class)
    public void testForNullPorts() throws Exception {
        DomainConfig domainConfig = new DomainConfig("test", null);
        domainConfig.add(DomainConfig.K_VALIDATE_PORTS, Boolean.TRUE);
        _portValidator = new DomainPortValidator(domainConfig, new Properties());
        _portValidator.validateAndSetPorts();
    }

    @Test (expectedExceptions = DomainException.class)
    public void testForNonNumericPort() throws Exception {
        DomainConfig domainConfig = new DomainConfig("test", null);
        domainConfig.add(DomainConfig.K_VALIDATE_PORTS, Boolean.TRUE);
        domainConfig.add(DomainConfig.K_ADMIN_PORT, "admin2");
        _portValidator = new DomainPortValidator(domainConfig, new Properties());
        _portValidator.validateAndSetPorts();
    }

    @Test (expectedExceptions = DomainException.class)
    public void testForNegativePort() throws Exception {
        DomainConfig domainConfig = new DomainConfig("test", null);
        domainConfig.add(DomainConfig.K_VALIDATE_PORTS, Boolean.TRUE);
        domainConfig.add(DomainConfig.K_ADMIN_PORT, "-2");
        _portValidator = new DomainPortValidator(domainConfig, new Properties());
        _portValidator.validateAndSetPorts();
    }

    @Test (expectedExceptions = DomainException.class)
    public void testForPortValueZero() throws Exception {
        DomainConfig domainConfig = new DomainConfig("test", null);
        domainConfig.add(DomainConfig.K_VALIDATE_PORTS, Boolean.TRUE);
        domainConfig.add(DomainConfig.K_ADMIN_PORT, "0");
        _portValidator = new DomainPortValidator(domainConfig, new Properties());
        _portValidator.validateAndSetPorts();
    }

    @Test (expectedExceptions = DomainException.class)
    public void testForMaxPort() throws Exception {
        DomainConfig domainConfig = new DomainConfig("test", null);
        domainConfig.add(DomainConfig.K_VALIDATE_PORTS, Boolean.TRUE);
        domainConfig.add(DomainConfig.K_ADMIN_PORT, String.valueOf((DomainPortValidator.PORT_MAX_VAL + 1)));
        _portValidator = new DomainPortValidator(domainConfig, new Properties());
        _portValidator.validateAndSetPorts();
    }
}
