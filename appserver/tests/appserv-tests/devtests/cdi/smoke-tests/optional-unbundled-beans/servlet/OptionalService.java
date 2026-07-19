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


//An optional service that extends ClassUnavailableAtRuntime
//This optional service bean is not used
//and the superclass of this bean is unavailable at runtime

public class OptionalService extends ClassUnavailableAtRuntime{
    public OptionalService(){
        System.out.println("OptionalService instantiated");
    }
}
