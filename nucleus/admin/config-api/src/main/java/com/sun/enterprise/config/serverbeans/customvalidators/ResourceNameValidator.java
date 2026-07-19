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


package com.sun.enterprise.config.serverbeans.customvalidators;


import com.sun.enterprise.config.serverbeans.BindableResource;
import com.sun.enterprise.config.serverbeans.Domain;
import com.sun.enterprise.config.serverbeans.Resource;
import com.sun.enterprise.config.serverbeans.ResourcePool;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;


public class ResourceNameValidator
    implements ConstraintValidator<ResourceNameConstraint, Resource> {

    public void initialize(final ResourceNameConstraint constraint) {
    }

    @Override
    public boolean isValid(final Resource resource,
        final ConstraintValidatorContext constraintValidatorContext) {
        if(resource.getParent().getParent() instanceof Domain){
            if(resource instanceof BindableResource){
                if(((BindableResource)resource).getJndiName().contains(":")){
                    return false;
                }
            }else if(resource instanceof ResourcePool){
                if(((ResourcePool)resource).getName().contains(":")){
                    return false;
                }
            }
        }
        return true;
    }
}

