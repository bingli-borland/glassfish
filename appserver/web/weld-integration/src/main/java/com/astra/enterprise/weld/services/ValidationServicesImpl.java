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


package com.astra.enterprise.weld.services;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;

import org.jboss.weld.validation.spi.ValidationServices;

public class ValidationServicesImpl implements ValidationServices {

    private final ValidatorFactory validatorFactory;

    public ValidationServicesImpl() {
        this.validatorFactory = Validation.buildDefaultValidatorFactory();
    }

    public ValidatorFactory getDefaultValidatorFactory() {
        return validatorFactory;
    }

    public void cleanup() {}

}

