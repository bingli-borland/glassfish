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


package com.astra.enterprise.grizzly.config.dom;

import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class NetworkAddressValidator implements ConstraintValidator<NetworkAddress, String> {
    public void initialize(final NetworkAddress networkAddress) {
    }

    public boolean isValid(final String s, final ConstraintValidatorContext constraintValidatorContext) {
        try {
            //noinspection ResultOfMethodCallIgnored
            InetAddress.getByName(s);
            return true;
        } catch (UnknownHostException e) {
            return s != null
                    && s.charAt(0) == '$'
                    && s.charAt(1) == '{'
                    && s.charAt(s.length() - 1) == '}';
        }
    }
}
