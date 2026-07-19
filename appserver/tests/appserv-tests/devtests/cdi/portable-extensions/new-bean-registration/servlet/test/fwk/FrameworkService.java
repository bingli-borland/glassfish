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


package test.fwk;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.inject.Qualifier;

@Qualifier
@Target({ TYPE, METHOD, PARAMETER, FIELD })
@Retention(RetentionPolicy.RUNTIME)

/**
 * A CDI Qualifier that represents a reference to a
 * service in the framework. If this qualifiers annotates an injection point, 
 * the framework extension discovers and instantiates
 * a service implementing the service interface type of the injection point
 * and makes it available for injection to that injection point.
 */ 
public @interface FrameworkService {
    /**
     * Determines if the service reference that is injected
     * refers to a dynamic proxy or the actual service reference obtained
     * from the framework service registry  
     */
   boolean dynamic() default false; //dynamic
   
   /**
    * service discovery criteria
    */
   String serviceCriteria() default ""; 
   
   /**
    * wait specified in millis. -1 indicates indefinite wait
    */
   int waitTimeout() default -1; 
}
