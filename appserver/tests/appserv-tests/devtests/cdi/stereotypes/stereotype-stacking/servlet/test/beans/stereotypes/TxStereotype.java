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


package test.beans.stereotypes;

import static java.lang.annotation.ElementType.TYPE;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import test.beans.interceptors.Transactional;


@javax.enterprise.inject.Stereotype
@Retention(RetentionPolicy.RUNTIME)
@Target({ TYPE })
@Transactional
public @interface TxStereotype {

}
