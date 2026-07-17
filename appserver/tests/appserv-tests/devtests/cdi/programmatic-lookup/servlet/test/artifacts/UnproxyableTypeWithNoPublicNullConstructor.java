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


package test.artifacts;

import java.io.Serializable;

import javax.enterprise.context.Dependent;

@Dependent
public class UnproxyableTypeWithNoPublicNullConstructor implements UnproxyableType, Serializable{
    //private null ctor
    private UnproxyableTypeWithNoPublicNullConstructor(){
        
    }

}
