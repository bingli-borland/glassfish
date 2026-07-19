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


package com.astra.enterprise.ejb.api;



/**
 *
 * @author Kenneth Saks
 */

import org.jvnet.hk2.annotations.Contract;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;

/**
 * Various container services needed by other modules. E.g., the
 * JSR 299 integration module.
 */

@Contract
public interface EjbContainerServices extends Serializable {


    public <S> S  getBusinessObject(Object ejbRef, java.lang.Class<S> sClass);

    public void remove(Object ejbRef);

    public boolean isRemoved(Object ejbRef);

    public boolean isEjbManagedObject(Object ejbDesc, Class c);

}
